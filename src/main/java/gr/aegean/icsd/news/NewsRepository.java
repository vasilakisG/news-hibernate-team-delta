
package gr.aegean.icsd.news;

import java.util.List;
import jakarta.persistence.EntityManager;

public class NewsRepository {

    public void persist(EntityManager em, News news) {
        em.persist(news);
    }

    public News findById(EntityManager em, Long id) {
        return em.find(News.class, id);
    }

    public long count(EntityManager em) {
        return em.createQuery("select count(n) from News n", Long.class)
                .getSingleResult();
    }

    public List<News> findPublished(EntityManager em) {
        return em.createQuery(
                "select n from News n where n.status = :status order by n.id", News.class)
                .setParameter("status", NewsStatus.PUBLISHED)
                .getResultList();
    }

    public List<News> searchPublishedByTitle(EntityManager em, String normalizedKeyword) {
        return em.createQuery(
                "select n from News n where n.status = :status "
                + "and locate(:keyword, lower(n.title)) > 0 order by n.id", News.class)
                .setParameter("status", NewsStatus.PUBLISHED)
                .setParameter("keyword", normalizedKeyword)
                .getResultList();
    }
}

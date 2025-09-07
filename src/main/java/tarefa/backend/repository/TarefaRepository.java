package tarefa.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import tarefa.backend.model.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
}

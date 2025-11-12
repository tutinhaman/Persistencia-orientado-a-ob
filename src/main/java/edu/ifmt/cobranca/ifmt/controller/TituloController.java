package edu.ifmt.cobranca.ifmt.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import edu.ifmt.cobranca.ifmt.model.Titulo;
import edu.ifmt.cobranca.ifmt.repository.TitulosRepository;

@Controller
@RequestMapping("/titulos")
public class TituloController {

    private final TitulosRepository repo;

    public TituloController(TitulosRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("titulo", new Titulo());
        return "CadastroTitulo";
    }

    @PostMapping
    public String salvar(Titulo titulo) {
        repo.save(titulo);
        return "redirect:/titulos/novo";
    }
}

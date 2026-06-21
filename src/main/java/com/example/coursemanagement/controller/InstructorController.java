package com.example.coursemanagement.controller;


import com.example.coursemanagement.dto.InstructorCreateRequest;
import com.example.coursemanagement.model.Instructor;
import com.example.coursemanagement.service.InstructorService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/instructors")
public class InstructorController {

    private final InstructorService instructorService;

    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    @GetMapping
    public List<Instructor> getAllInstructors() {
        return instructorService.findAllInstructors();
    }

    @GetMapping("/{id}")
    public Instructor getInstructorById(@PathVariable Long id) {
        return instructorService.findInstructorById(id);
    }

    @PostMapping
    public Instructor createInstructor(@Valid @RequestBody InstructorCreateRequest request){
        return instructorService.createInstructor(request);
    }
}

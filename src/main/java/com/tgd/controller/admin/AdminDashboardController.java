package com.tgd.controller.admin;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tgd.dto.response.DashboardResponse;
import com.tgd.enums.TimeLabel;
import com.tgd.service.AdminDashboardService;

@RestController
@RequestMapping("/admin/dashboard")
public class AdminDashboardController {

	private final AdminDashboardService dashboardService;

	@GetMapping
	public ResponseEntity<DashboardResponse> getDashboard(
			@RequestParam(name = "period", defaultValue = "DAILY") TimeLabel period) {
		return ResponseEntity.ok(dashboardService.getDashboardData(period));
	}

	public AdminDashboardController(AdminDashboardService dashboardService) {
		super();
		this.dashboardService = dashboardService;
	}

}
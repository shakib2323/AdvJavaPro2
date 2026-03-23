package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
@WebServlet("/fs")
public class Task1 extends GenericServlet{

	public void service(ServletRequest req,ServletResponse res) throws ServletException, IOException
	{
		PrintWriter pw=res.getWriter();
		res.setContentType("text/html");
		String EmpName=req.getParameter("Ename");
		String EmpId=req.getParameter("empid");
		int EmpSal = Integer.parseInt(req.getParameter("empsal"));
		int EmpExp = Integer.parseInt(req.getParameter("empexp"));
         pw.println("<center><h1>");
         pw.println("EmpName: "+EmpName+"<br><br>");
         pw.println("EmpId: "+EmpId+"<br><br>");
         pw.println("EmpExp: "+EmpExp+"<br><br>");
        
         
		int empsal=0;
		if(EmpExp>=5)
		{
			empsal=EmpSal*5/100;
			pw.println("EmpSal: "+(EmpSal+empsal)+"<br><br>");
			
		}else
		{
			pw.println("EmpSal: "+EmpSal+"<br><br>");
		}
	
	}
	
}

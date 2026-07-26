/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package nexus.pp;

/**
 *
 * @author Usuario
 */
import java.io.*;

public class nexuspp {
	static BufferedReader bufEntrada = new BufferedReader(new InputStreamReader(System.in));

	public static void inicializardisponibilidad(int disponibilidad[][]) {
		int i;
		int j;
		for (i=0; i<=19; ++i) {
			for (j=0; j<=14; ++j) {
				disponibilidad[i][j] = 0;
			}
		}
	}

	public static int calculartotalasesorias(int tutorent[][], int numtutores) {
		int i;
		int total;
		total = 0;
		for (i=0; i<=numtutores-1; ++i) {
			total = total+tutorent[i][2];
		}
		return total;
	}

	public static boolean existeusuariotutor(String tutorcad[][], int numtutores, String usuariobuscado) {
		boolean existe;
		int i;
		existe = false;
		for (i=0; i<=numtutores-1; ++i) {
			if (tutorcad[i][1].equals(usuariobuscado)) {
				existe = true;
			}
		}
		return existe;
	}

	public static boolean existeusuarioestudiante(String estudiantecad[][], int numestudiantes, String usuariobuscado) {
		boolean existe;
		int i;
		existe = false;
		for (i=0; i<=numestudiantes-1; ++i) {
			if (estudiantecad[i][1].equals(usuariobuscado)) {
				existe = true;
			}
		}
		return existe;
	}

	public static int buscarestudianteacceso(String estudiantecad[][], int numestudiantes, String usuarioingresado, String claveingresada) {
		int i;
		int posicion;
		posicion = -1;
		for (i=0; i<=numestudiantes-1; ++i) {
			if (estudiantecad[i][1].equals(usuarioingresado)) {
				if (estudiantecad[i][2].equals(claveingresada)) {
					posicion = i;
				}
			}
		}
		return posicion;
	}

	public static int buscartutoracceso(String tutorcad[][], int numtutores, String usuarioingresado, String claveingresada) {
		int i;
		int posicion;
		posicion = -1;
		for (i=0; i<=numtutores-1; ++i) {
			if (tutorcad[i][1].equals(usuarioingresado)) {
				if (tutorcad[i][2].equals(claveingresada)) {
					posicion = i;
				}
			}
		}
		return posicion;
	}

	public static double calcularpromediohorastutor(int tutorent[][], int postutor) {
		double promedio;
		if (tutorent[postutor][2]>0) {
			promedio = (double) tutorent[postutor][3]/tutorent[postutor][2];
		} else {
			promedio = 0;
		}
		return promedio;
	}

	public static boolean existetutormateria(int tutorent[][], int numtutores, int materiabuscada) {
		boolean existe;
		int i;
		existe = false;
		for (i=0; i<=numtutores-1; ++i) {
			if (tutorent[i][0]==materiabuscada) {
				existe = true;
			}
		}
		return existe;
	}

	public static double calcularcompatibilidadtutor(int tutorent[][], double tutorreal[][], int disponibilidad[][], int postutor, int modalidadbuscada, int horariobuscado, double presupuestomaximo) {
		int criterioscumplidos;
		double porcentaje;
		criterioscumplidos = 0;
		// Verificar horario
		if (disponibilidad[postutor][horariobuscado]==1) {
			criterioscumplidos = criterioscumplidos+1;
		}
		// Verificar modalidad
		if (tutorent[postutor][1]==modalidadbuscada) {
			criterioscumplidos = criterioscumplidos+1;
		}
		// Verificar presupuesto
		if (tutorreal[postutor][0]<=presupuestomaximo) {
			criterioscumplidos = criterioscumplidos+1;
		}
		// Calcular porcentaje real
		porcentaje = (criterioscumplidos*100.0)/3;
		porcentaje = Math.round(porcentaje*100)/100.0;
		return porcentaje;
	}

	public static int convertiropcionnumerica(String opciontexto) {
		int numero;
		numero = -1;
		switch (opciontexto) {
		case "0":
			numero = 0;
			break;
		case "1":
			numero = 1;
			break;
		case "2":
			numero = 2;
			break;
		case "3":
			numero = 3;
			break;
		case "4":
			numero = 4;
			break;
		case "5":
			numero = 5;
			break;
		case "6":
			numero = 6;
			break;
		case "7":
			numero = 7;
			break;
		case "8":
			numero = 8;
			break;
		case "9":
			numero = 9;
			break;
		case "10":
			numero = 10;
			break;
		case "11":
			numero = 11;
			break;
		case "12":
			numero = 12;
			break;
		case "13":
			numero = 13;
			break;
		case "14":
			numero = 14;
			break;
		case "15":
			numero = 15;
			break;
		case "16":
			numero = 16;
			break;
		case "17":
			numero = 17;
			break;
		case "18":
			numero = 18;
			break;
		case "19":
			numero = 19;
			break;
		case "20":
			numero = 20;
			break;
		}
		return numero;
	}

	public static boolean esnumerodecimal(String texto) {
		int cantidadpuntos;
		String caracter;
		int i;
		boolean valido;
		valido = true;
		cantidadpuntos = 0;
		if (texto.length()==0) {
			valido = false;
		}
		for (i=0; i<=texto.length()-1; ++i) {
			caracter = texto.substring(i, i+1);
			switch (caracter) {
			case "0":
				valido = valido;
				break;
			case "1":
				valido = valido;
				break;
			case "2":
				valido = valido;
				break;
			case "3":
				valido = valido;
				break;
			case "4":
				valido = valido;
				break;
			case "5":
				valido = valido;
				break;
			case "6":
				valido = valido;
				break;
			case "7":
				valido = valido;
				break;
			case "8":
				valido = valido;
				break;
			case "9":
				valido = valido;
				break;
			case ".":
				cantidadpuntos = cantidadpuntos+1;
				if (cantidadpuntos>1) {
					valido = false;
				}
				break;
			default:
				valido = false;
			}
		}
		if (texto.equals(".")) {
			valido = false;
		}
		return valido;
	}

	// /REGISTRAR TUTOR
	public static int registrartutor(String tutorcad[][], int numtutores) throws IOException {
		String clavenueva;
		String nombrenuevo;
		String usuarionuevo;
		boolean usuariorepetido;
		if (numtutores<20) {
			System.out.println("");
			System.out.println("REGISTRARSE");
			System.out.println("Ingrese su nombre completo:");
			nombrenuevo = bufEntrada.readLine();
			do {
				System.out.println("Ingrese su usuario:");
				usuarionuevo = bufEntrada.readLine();
				usuariorepetido = existeusuariotutor(tutorcad, numtutores, usuarionuevo);
				if (usuariorepetido==true) {
					System.out.println("Upsi, parece que ese usuario ya existe...");
					System.out.println("Ingresa uno más creativo :)");
				}
			} while (usuariorepetido!=false);
			System.out.println("Ingrese su contraseña:");
			clavenueva = bufEntrada.readLine();
			tutorcad[numtutores][0] = nombrenuevo;
			tutorcad[numtutores][1] = usuarionuevo;
			tutorcad[numtutores][2] = clavenueva;
			numtutores = numtutores+1;
			System.out.println("Tutor registrado correctamente.");
			System.out.println("Total de tutores: "+numtutores);
		} else {
			System.out.println("No hay espacio para registrar mas tutores.");
		}
		return numtutores;
	}

	// /MENU TUTOR
	public static void menututor(String tutorcad[][], String estudiantecad[][], int tutorent[][], double tutorreal[][], int disponibilidad[][], int reservasent[][], int numreservas, int postutor) throws IOException {
		String opciontutor;
		do {
			System.out.println("");
			System.out.println("===== MENU DEL TUTOR =====");
			System.out.println("Bienvenido, "+tutorcad[postutor][0]);
			System.out.println("1. Configurar materia");
			System.out.println("2. Configurar modalidad");
			System.out.println("3. Configurar costo por hora");
			System.out.println("4. Configurar disponibilidad");
			System.out.println("5. Ver estudiantes asignados");
			System.out.println("6. Ver estadisticas");
			System.out.println("0. Cerrar sesion");
			System.out.println("Seleccione una opcion:");
			opciontutor = bufEntrada.readLine();
			switch (opciontutor) {
			case "1":
				configurarmateriatutor(tutorent, postutor);
				break;
			case "2":
				configurarmodalidadtutor(tutorent, postutor);
				break;
			case "3":
				configurarcostotutor(tutorreal, postutor);
				break;
			case "4":
				configurardisponibilidadtutor(disponibilidad, postutor);
				break;
			case "5":
				verestudiantesasignados(estudiantecad, reservasent, numreservas, postutor);
				break;
			case "6":
				verestadisticastutor(tutorcad, tutorent, postutor);
				break;
			case "0":
				System.out.println("");
				System.out.println("Sesion del tutor cerrada correctamente.");
				break;
			default:
				System.out.println("");
				System.out.println("Opcion invalida. Intente nuevamente.");
			}
		} while (!opciontutor.equals("0"));
	}

	// /INICIAR SESION TUTOR
	public static void iniciarsesiontutor(String tutorcad[][], String estudiantecad[][], int tutorent[][], double tutorreal[][], int disponibilidad[][], int reservasent[][], int numreservas, int numtutores) throws IOException {
		String claveingresada;
		int postutor;
		String usuarioingresado;
		postutor = -1;
		do {
			System.out.println("");
			System.out.println("===== INICIAR SESION COMO TUTOR =====");
			System.out.println("Ingrese su usuario:");
			usuarioingresado = bufEntrada.readLine();
			System.out.println("Ingrese su contrasena:");
			claveingresada = bufEntrada.readLine();
			postutor = buscartutoracceso(tutorcad, numtutores, usuarioingresado, claveingresada);
			if (postutor==-1) {
				System.out.println("");
				System.out.println("Usuario o contrasena incorrectos.");
				System.out.println("Intente nuevamente.");
			}
		} while (postutor==-1);
		System.out.println("");
		System.out.println("Acceso permitido.");
		System.out.println("Bienvenido, "+tutorcad[postutor][0]);
		menututor(tutorcad, estudiantecad, tutorent, tutorreal, disponibilidad, reservasent, numreservas, postutor);
	}

	// /MATERIAS tutor
	public static void configurarmateriatutor(int tutorent[][], int postutor) throws IOException {
		String opcionmateria;
		boolean terminar;
		terminar = false;
		do {
			System.out.println("");
			System.out.println("===== CONFIGURAR MATERIA =====");
			System.out.println("1. Algebra");
			System.out.println("2. Fisica");
			System.out.println("3. Calculo");
			System.out.println("4. Programacion");
			System.out.println("5. Estadistica");
			System.out.println("0. Regresar al menu del tutor");
			System.out.println("Seleccione una opcion:");
			opcionmateria = bufEntrada.readLine();
			switch (opcionmateria) {
			case "1":
				tutorent[postutor][0] = 1;
				System.out.println("Materia registrada: Algebra");
				terminar = true;
				break;
			case "2":
				tutorent[postutor][0] = 2;
				System.out.println("Materia registrada: Fisica");
				terminar = true;
				break;
			case "3":
				tutorent[postutor][0] = 3;
				System.out.println("Materia registrada: Calculo");
				terminar = true;
				break;
			case "4":
				tutorent[postutor][0] = 4;
				System.out.println("Materia registrada: Programacion");
				terminar = true;
				break;
			case "5":
				tutorent[postutor][0] = 5;
				System.out.println("Materia registrada: Estadistica");
				terminar = true;
				break;
			case "0":
				System.out.println("Regresando al menu del tutor...");
				terminar = true;
				break;
			default:
				System.out.println("Opcion invalida. Intente nuevamente.");
			}
		} while (terminar!=true);
	}

	// /MODALIDAD TUTOR
	public static void configurarmodalidadtutor(int tutorent[][], int postutor) throws IOException {
		String opcionmodalidad;
		boolean opcionvalida;
		opcionvalida = false;
		do {
			System.out.println("");
			System.out.println("MODALIDAD");
			System.out.println("1. Virtual");
			System.out.println("2. Presencial");
			System.out.println("Seleccione la modalidad que ofrece:");
			opcionmodalidad = bufEntrada.readLine();
			switch (opcionmodalidad) {
			case "1":
				tutorent[postutor][1] = 1;
				System.out.println("Modalidad registrada: Virtual");
				opcionvalida = true;
				break;
			case "2":
				tutorent[postutor][1] = 2;
				System.out.println("Modalidad registrada: Presencial");
				opcionvalida = true;
				break;
			default:
				System.out.println("Opcion invalida. Intente nuevamente.");
			}
		} while (opcionvalida!=true);
	}

	// /COSTO TUTOR
	public static void configurarcostotutor(double tutorreal[][], int postutor) throws IOException {
		double costonuevo;
		String costotexto;
		boolean entradavalida;
		costonuevo = 0;
		entradavalida = false;
		do {
			System.out.println("");
			System.out.println("===== CONFIGURAR COSTO POR HORA =====");
			System.out.println("Ingrese el costo por hora:");
			System.out.println("Ejemplo: 4.50");
			costotexto = bufEntrada.readLine();
			if (esnumerodecimal(costotexto)==true) {
				costonuevo = Double.parseDouble(costotexto);
				if (costonuevo>0) {
					entradavalida = true;
				} else {
					System.out.println("El costo debe ser mayor que cero.");
				}
			} else {
				System.out.println("Entrada invalida. Ingrese solamente numeros.");
			}
		} while (entradavalida!=true);
		tutorreal[postutor][0] = costonuevo;
		System.out.println("Costo por hora registrado correctamente.");
	}

	// /DISPONIBILIDAD TUTOR
	public static void configurardisponibilidadtutor(int disponibilidad[][], int postutor) throws IOException {
		String estado;
		boolean estadovalido;
		boolean horariovalido;
		int indicehorario;
		String opcionhorario;
		do {
			indicehorario = -1;
			System.out.println("");
			System.out.println("===== CONFIGURAR DISPONIBILIDAD =====");
			System.out.println("1. Lunes de 14:00 a 16:00");
			System.out.println("2. Lunes de 16:00 a 18:00");
			System.out.println("3. Lunes de 19:00 a 21:00");
			System.out.println("4. Martes de 14:00 a 16:00");
			System.out.println("5. Martes de 16:00 a 18:00");
			System.out.println("6. Martes de 19:00 a 21:00");
			System.out.println("7. Miercoles de 14:00 a 16:00");
			System.out.println("8. Miercoles de 16:00 a 18:00");
			System.out.println("9. Miercoles de 19:00 a 21:00");
			System.out.println("10. Jueves de 14:00 a 16:00");
			System.out.println("11. Jueves de 16:00 a 18:00");
			System.out.println("12. Jueves de 19:00 a 21:00");
			System.out.println("13. Viernes de 14:00 a 16:00");
			System.out.println("14. Viernes de 16:00 a 18:00");
			System.out.println("15. Viernes de 19:00 a 21:00");
			System.out.println("0. Finalizar configuracion");
			System.out.println("Seleccione un horario:");
			opcionhorario = bufEntrada.readLine();
			horariovalido = true;
			switch (opcionhorario) {
			case "0":
				System.out.println("Configuracion de disponibilidad finalizada.");
				break;
			case "1":
				indicehorario = 0;
				break;
			case "2":
				indicehorario = 1;
				break;
			case "3":
				indicehorario = 2;
				break;
			case "4":
				indicehorario = 3;
				break;
			case "5":
				indicehorario = 4;
				break;
			case "6":
				indicehorario = 5;
				break;
			case "7":
				indicehorario = 6;
				break;
			case "8":
				indicehorario = 7;
				break;
			case "9":
				indicehorario = 8;
				break;
			case "10":
				indicehorario = 9;
				break;
			case "11":
				indicehorario = 10;
				break;
			case "12":
				indicehorario = 11;
				break;
			case "13":
				indicehorario = 12;
				break;
			case "14":
				indicehorario = 13;
				break;
			case "15":
				indicehorario = 14;
				break;
			default:
				System.out.println("Opcion invalida. Seleccione del 0 al 15.");
				horariovalido = false;
			}
			if (horariovalido==true) {
				if (!opcionhorario.equals("0")) {
					estadovalido = false;
					do {
						System.out.println("");
						System.out.println("Seleccione el estado del horario:");
						System.out.println("1. Disponible");
						System.out.println("0. No disponible");
						estado = bufEntrada.readLine();
						switch (estado) {
						case "0":
							disponibilidad[postutor][indicehorario] = 0;
							estadovalido = true;
							System.out.println("Horario marcado como no disponible.");
							break;
						case "1":
							disponibilidad[postutor][indicehorario] = 1;
							estadovalido = true;
							System.out.println("Horario marcado como disponible.");
							break;
						default:
							System.out.println("Estado invalido. Ingrese 0 o 1.");
						}
					} while (estadovalido!=true);
				}
			}
		} while (!opcionhorario.equals("0"));
	}

	// /VER ESTUDIANTES ASIGNADOS
	public static void verestudiantesasignados(String estudiantecad[][], int reservasent[][], int numreservas, int postutor) {
		int codigohorario;
		int codigomateria;
		int codigomodalidad;
		boolean encontrado;
		int i;
		String nombrehorario;
		String nombremateria;
		String nombremodalidad;
		int posestudiantereserva;
		encontrado = false;
		System.out.println("");
		System.out.println("===== ESTUDIANTES ASIGNADOS =====");
		if (numreservas==0) {
			System.out.println("Todavia no existen reservas registradas.");
		} else {
			for (i=0; i<=numreservas-1; ++i) {
				if (reservasent[i][1]==postutor) {
					posestudiantereserva = reservasent[i][0];
					codigomateria = reservasent[i][2];
					codigohorario = reservasent[i][3];
					codigomodalidad = reservasent[i][4];
					// Convertir materia
					switch (codigomateria) {
					case 1:
						nombremateria = "Algebra";
						break;
					case 2:
						nombremateria = "Fisica";
						break;
					case 3:
						nombremateria = "Calculo";
						break;
					case 4:
						nombremateria = "Programacion";
						break;
					case 5:
						nombremateria = "Estadistica";
						break;
					default:
						nombremateria = "Sin configurar";
					}
					// Convertir horario
					switch (codigohorario) {
					case 0:
						nombrehorario = "Lunes de 14:00 a 16:00";
						break;
					case 1:
						nombrehorario = "Lunes de 16:00 a 18:00";
						break;
					case 2:
						nombrehorario = "Lunes de 19:00 a 21:00";
						break;
					case 3:
						nombrehorario = "Martes de 14:00 a 16:00";
						break;
					case 4:
						nombrehorario = "Martes de 16:00 a 18:00";
						break;
					case 5:
						nombrehorario = "Martes de 19:00 a 21:00";
						break;
					case 6:
						nombrehorario = "Miercoles de 14:00 a 16:00";
						break;
					case 7:
						nombrehorario = "Miercoles de 16:00 a 18:00";
						break;
					case 8:
						nombrehorario = "Miercoles de 19:00 a 21:00";
						break;
					case 9:
						nombrehorario = "Jueves de 14:00 a 16:00";
						break;
					case 10:
						nombrehorario = "Jueves de 16:00 a 18:00";
						break;
					case 11:
						nombrehorario = "Jueves de 19:00 a 21:00";
						break;
					case 12:
						nombrehorario = "Viernes de 14:00 a 16:00";
						break;
					case 13:
						nombrehorario = "Viernes de 16:00 a 18:00";
						break;
					case 14:
						nombrehorario = "Viernes de 19:00 a 21:00";
						break;
					default:
						nombrehorario = "Sin configurar";
					}
					// Convertir modalidad
					switch (codigomodalidad) {
					case 1:
						nombremodalidad = "Virtual";
						break;
					case 2:
						nombremodalidad = "Presencial";
						break;
					default:
						nombremodalidad = "Sin configurar";
					}
					System.out.println("");
					System.out.println("Estudiante: "+estudiantecad[posestudiantereserva][0]);
					System.out.println("Materia: "+nombremateria);
					System.out.println("Dia y horario: "+nombrehorario);
					System.out.println("Modalidad: "+nombremodalidad);
					System.out.println("Duracion: "+reservasent[i][5]+" hora(s)");
					encontrado = true;
				}
			}
			if (encontrado==false) {
				System.out.println("No tiene estudiantes asignados actualmente.");
			}
		}
	}

	// /ESTADISTICA DE TUTOR
	public static void verestadisticastutor(String tutorcad[][], int tutorent[][], int postutor) {
		double promediohoras;
		promediohoras = calcularpromediohorastutor(tutorent, postutor);
		System.out.println("");
		System.out.println("===== ESTADISTICAS DEL TUTOR =====");
		System.out.println("Tutor: "+tutorcad[postutor][0]);
		System.out.println("Asesorias realizadas: "+tutorent[postutor][2]);
		System.out.println("Horas impartidas: "+tutorent[postutor][3]);
		System.out.println("Promedio de horas por asesoria: "+promediohoras);
	}

	// /REGISTRAR ESTUDIANTE
	public static int registrarestudiante(String estudiantecad[][], int numestudiantes) throws IOException {
		String clavenueva;
		String nombrenuevo;
		String usuarionuevo;
		boolean usuariorepetido;
		if (numestudiantes<20) {
			System.out.println("");
			System.out.println("REGISTRARSE");
			System.out.println("Ingrese su nombre completo:");
			nombrenuevo = bufEntrada.readLine();
			do {
				System.out.println("Ingrese su usuario:");
				usuarionuevo = bufEntrada.readLine();
				usuariorepetido = existeusuarioestudiante(estudiantecad, numestudiantes, usuarionuevo);
				if (usuariorepetido==true) {
					System.out.println("Upsi, parece que ese usuario ya existe...");
					System.out.println("Ingresa uno más creativo :)");
				}
			} while (usuariorepetido!=false);
			System.out.println("Ingrese su contraseña:");
			clavenueva = bufEntrada.readLine();
			estudiantecad[numestudiantes][0] = nombrenuevo;
			estudiantecad[numestudiantes][1] = usuarionuevo;
			estudiantecad[numestudiantes][2] = clavenueva;
			numestudiantes = numestudiantes+1;
			System.out.println("Estudiante registrado correctamente.");
		} else {
			System.out.println("No hay espacio para registrar mas estudiantes.");
		}
		return numestudiantes;
	}

	// /MENU ESTUDIANTE
	public static int menuestudiante(String estudiantecad[][], String tutorcad[][], int tutorent[][], double tutorreal[][], int disponibilidad[][], int reservasent[][], double reservasreal[][], int numreservas, int numtutores, int posestudiante) throws IOException {
		String opcionestudiante;
		int numreservaslocal;
		numreservaslocal = numreservas;
		do {
			System.out.println("");
			System.out.println("===== MENU DEL ESTUDIANTE =====");
			System.out.println("Bienvenido, "+estudiantecad[posestudiante][0]);
			System.out.println("1. Buscar tutor recomendado");
			System.out.println("2. Elegir tutor directamente");
			System.out.println("3. Ver mis tutorias");
			System.out.println("0. Cerrar sesion");
			System.out.println("Seleccione una opcion:");
			opcionestudiante = bufEntrada.readLine();
			switch (opcionestudiante) {
			case "1":
				numreservaslocal = buscartutorrecomendado(tutorcad, tutorent, tutorreal, disponibilidad, numtutores, reservasent, reservasreal, numreservaslocal, posestudiante);
				break;
			case "2":
				numreservaslocal = elegirtutordirectamente(tutorcad, tutorent, tutorreal, disponibilidad, numtutores, reservasent, reservasreal, numreservaslocal, posestudiante);
				break;
			case "3":
				vermistutorias(tutorcad, reservasent, reservasreal, numreservaslocal, posestudiante);
				break;
			case "0":
				System.out.println("");
				System.out.println("Sesion cerrada correctamente.");
				break;
			default:
				System.out.println("");
				System.out.println("Opcion invalida. Intente nuevamente.");
			}
		} while (!opcionestudiante.equals("0"));
		return numreservaslocal;
	}

	// /INICIAR SESION ESTUDIANTE
	public static int iniciarsesionestudiante(String estudiantecad[][], String tutorcad[][], int tutorent[][], double tutorreal[][], int disponibilidad[][], int reservasent[][], double reservasreal[][], int numreservas, int numestudiantes, int numtutores) throws IOException {
		String claveingresada;
		int posestudiante;
		String usuarioingresado;
		posestudiante = -1;
		do {
			System.out.println("");
			System.out.println("===== INICIAR SESION COMO ESTUDIANTE =====");
			System.out.println("Ingrese su usuario:");
			usuarioingresado = bufEntrada.readLine();
			System.out.println("Ingrese su contrasena:");
			claveingresada = bufEntrada.readLine();
			posestudiante = buscarestudianteacceso(estudiantecad, numestudiantes, usuarioingresado, claveingresada);
			if (posestudiante==-1) {
				System.out.println("");
				System.out.println("Usuario o contrasena incorrectos.");
				System.out.println("Intente nuevamente.");
			}
		} while (posestudiante==-1);
		System.out.println("");
		System.out.println("Acceso permitido.");
		System.out.println("Bienvenido, "+estudiantecad[posestudiante][0]);
		numreservas = menuestudiante(estudiantecad, tutorcad, tutorent, tutorreal, disponibilidad, reservasent, reservasreal, numreservas, numtutores, posestudiante);
		return numreservas;
	}

	// /BUSCAR TUTOR RECOMENDADO para ESTUDIANTE
	public static int buscartutorrecomendado(String tutorcad[][], int tutorent[][], double tutorreal[][], int disponibilidad[][], int numtutores, int reservasent[][], double reservasreal[][], int numreservas, int posestudiante) throws IOException {
		double auxiliarporcentaje;
		int auxiliartutor;
		int cantidad;
		int cantidadmostrar;
		int coincidencias[];
		boolean existetutor;
		int horariobuscado;
		int i;
		int j;
		boolean materiavalida;
		int materiaseleccionada;
		int modalidadbuscada;
		int modalidadreserva;
		String opcionmateria;
		int opciontutor;
		String opciontutortexto;
		boolean opcionvalida;
		double porcentajecalculado;
		double porcentajes[];
		double presupuestomaximo;
		int postutorelegido;
		double criterios[];
		boolean salirbusqueda;
		coincidencias = new int[20];
		porcentajes = new double[20];
		materiaseleccionada = 0;
		postutorelegido = -1;
		opciontutor = -1;
		salirbusqueda = false;
		materiavalida = false;
		horariobuscado = -1;
		modalidadbuscada = -1;
		presupuestomaximo = 0;
		// ===================== SELECCIONAR MATERIA =====================
		do {
			System.out.println("");
			System.out.println("===== BUSCAR TUTOR RECOMENDADO =====");
			System.out.println("1. Algebra");
			System.out.println("2. Fisica");
			System.out.println("3. Calculo");
			System.out.println("4. Programacion");
			System.out.println("5. Estadistica");
			System.out.println("0. Regresar");
			System.out.println("Seleccione la materia que necesita:");
			opcionmateria = bufEntrada.readLine();
			switch (opcionmateria) {
			case "1":
				materiaseleccionada = 1;
				materiavalida = true;
				break;
			case "2":
				materiaseleccionada = 2;
				materiavalida = true;
				break;
			case "3":
				materiaseleccionada = 3;
				materiavalida = true;
				break;
			case "4":
				materiaseleccionada = 4;
				materiavalida = true;
				break;
			case "5":
				materiaseleccionada = 5;
				materiavalida = true;
				break;
			case "0":
				salirbusqueda = true;
				materiavalida = true;
				break;
			default:
				System.out.println("Materia invalida. Intente nuevamente.");
			}
		} while (materiavalida!=true);
		if (salirbusqueda==false) {
			existetutor = existetutormateria(tutorent, numtutores, materiaseleccionada);
			if (existetutor==true) {
				// Pedir horario, modalidad y presupuesto
				criterios = solicitarcriteriosbusqueda();
				modalidadbuscada = (int) criterios[0];
				horariobuscado = (int) criterios[1];
				presupuestomaximo = criterios[2];
				cantidad = 0;
				// ===================== CALCULAR COMPATIBILIDAD =====================
				for (i=0; i<=numtutores-1; ++i) {
					if (tutorent[i][0]==materiaseleccionada) {
						porcentajecalculado = calcularcompatibilidadtutor(tutorent, tutorreal, disponibilidad, i, modalidadbuscada, horariobuscado, presupuestomaximo);
						// Solo guardar tutores que tengan alguna compatibilidad
						if (porcentajecalculado>0) {
							coincidencias[cantidad] = i;
							porcentajes[cantidad] = porcentajecalculado;
							cantidad = cantidad+1;
						}
					}
				}
				if (cantidad>0) {
					// ===================== ORDENAR DE MAYOR A MENOR =====================
					if (cantidad>1) {
						for (i=0; i<=cantidad-2; ++i) {
							for (j=0; j<=cantidad-2-i; ++j) {
								if (porcentajes[j]<porcentajes[j+1]) {
									auxiliarporcentaje = porcentajes[j];
									porcentajes[j] = porcentajes[j+1];
									porcentajes[j+1] = auxiliarporcentaje;
									auxiliartutor = coincidencias[j];
									coincidencias[j] = coincidencias[j+1];
									coincidencias[j+1] = auxiliartutor;
								}
							}
						}
					}
					// ===================== CANTIDAD DE RESULTADOS =====================
					if (cantidad>3) {
						cantidadmostrar = 3;
					} else {
						cantidadmostrar = cantidad;
					}
					System.out.println("");
					System.out.println("Se encontraron "+cantidad+" tutor(es) con compatibilidad mayor que 0%.");
					System.out.println("Se mostraran hasta los 3 mejores resultados.");
					// ===================== MOSTRAR RECOMENDACIONES =====================
					System.out.println("");
					System.out.println("===== TUTORES RECOMENDADOS =====");
					for (i=0; i<=cantidadmostrar-1; ++i) {
						System.out.println("");
						System.out.println((i+1)+". "+tutorcad[coincidencias[i]][0]);
						System.out.println("   Materia: Compatible");
						// Verificar horario
						if (disponibilidad[coincidencias[i]][horariobuscado]==1) {
							System.out.println("   Horario: Compatible");
						} else {
							System.out.println("   Horario: No compatible");
							System.out.println("   El tutor no esta disponible en el horario seleccionado.");
						}
						// Verificar modalidad
						if (tutorent[coincidencias[i]][1]==modalidadbuscada) {
							System.out.println("   Modalidad: Compatible");
						} else {
							System.out.println("   Modalidad: No compatible");
							if (modalidadbuscada==1) {
								System.out.println("      Usted solicito modalidad virtual.");
								System.out.println("      El tutor solamente ofrece modalidad presencial.");
							} else {
								System.out.println("      Usted solicito modalidad presencial.");
								System.out.println("      El tutor solamente ofrece modalidad virtual.");
							}
						}
						// Verificar presupuesto
						if (tutorreal[coincidencias[i]][0]<=presupuestomaximo) {
							System.out.println("   Presupuesto: Compatible");
						} else {
							System.out.println("   Presupuesto: No compatible");
							System.out.println("   El tutor cobra $"+tutorreal[coincidencias[i]][0]+" por hora.");
							System.out.println("   Su presupuesto maximo es $"+presupuestomaximo+" por hora.");
						}
						System.out.println("   Costo por hora: $"+tutorreal[coincidencias[i]][0]);
						System.out.println("   Compatibilidad: "+porcentajes[i]+"%");
						if (porcentajes[i]==100) {
							System.out.println("   Resultado: Compatible");
						} else {
							System.out.println("   Resultado: Parcialmente compatible");
						}
					}
					// ===================== ELEGIR TUTOR =====================
					opcionvalida = false;
					do {
						System.out.println("");
						System.out.println("Seleccione uno de los tutores mostrados:");
						System.out.println("0. Regresar");
						opciontutortexto = bufEntrada.readLine();
						switch (opciontutortexto) {
						case "0":
							salirbusqueda = true;
							opcionvalida = true;
							break;
						case "1":
							if (cantidadmostrar>=1) {
								opciontutor = 1;
								opcionvalida = true;
							} else {
								System.out.println("Esa opcion no se encuentra disponible.");
							}
							break;
						case "2":
							if (cantidadmostrar>=2) {
								opciontutor = 2;
								opcionvalida = true;
							} else {
								System.out.println("Esa opcion no se encuentra disponible.");
							}
							break;
						case "3":
							if (cantidadmostrar>=3) {
								opciontutor = 3;
								opcionvalida = true;
							} else {
								System.out.println("Esa opcion no se encuentra disponible.");
							}
							break;
						default:
							System.out.println("Opcion invalida. Seleccione un tutor mostrado.");
						}
					} while (opcionvalida!=true);
					// ===================== REGISTRAR RESERVA =====================
					if (salirbusqueda==false) {
						postutorelegido = coincidencias[opciontutor-1];
						System.out.println("");
						System.out.println("Tutor seleccionado: "+tutorcad[postutorelegido][0]);
						System.out.println("Costo por hora: $"+tutorreal[postutorelegido][0]);
						System.out.println("Compatibilidad: "+porcentajes[opciontutor-1]+"%");
						// Solo se reserva si el horario esta disponible
						if (disponibilidad[postutorelegido][horariobuscado]==1) {
							// Se guarda la modalidad que realmente ofrece el tutor
							modalidadreserva = tutorent[postutorelegido][1];
							numreservas = registrarreserva(reservasent, reservasreal, numreservas, posestudiante, postutorelegido, materiaseleccionada, horariobuscado, modalidadreserva, disponibilidad, tutorent, presupuestomaximo, tutorreal[postutorelegido][0]);
						} else {
							System.out.println("");
							System.out.println("No se puede registrar la tutoria.");
							System.out.println("El tutor no esta disponible en el horario seleccionado.");
							System.out.println("Realice otra busqueda con un horario diferente.");
						}
					} else {
						System.out.println("Regresando al menu del estudiante...");
					}
				} else {
					System.out.println("");
					System.out.println("No se encontraron tutores compatibles con sus criterios.");
					System.out.println("Puede realizar otra busqueda cambiando el horario, modalidad o presupuesto.");
				}
			} else {
				System.out.println("");
				System.out.println("Actualmente no existen tutores para esta materia.");
			}
		} else {
			System.out.println("Regresando al menu del estudiante...");
		}
		return numreservas;
	}

	// /CRITERIOS DE BUSQUEDA del tutor para el estudiante
	public static double[] solicitarcriteriosbusqueda() throws IOException {
		int bloquebuscado;
		boolean bloquevalido;
		int diabuscado;
		boolean diavalido;
		boolean modalidadvalida;
		int modalidadbuscada;
		int horariobuscado;
		double presupuestomaximo;
		String opcionbloque;
		String opciondia;
		String opcionmodalidad;
		String presupuestotexto;
		boolean presupuestovalido;
		diabuscado = 0;
		bloquebuscado = 0;
		modalidadbuscada = 0;
		presupuestomaximo = 0;
		// ===================== DIA =====================
		diavalido = false;
		do {
			System.out.println("");
			System.out.println("===== SELECCIONE EL DIA =====");
			System.out.println("1. Lunes");
			System.out.println("2. Martes");
			System.out.println("3. Miercoles");
			System.out.println("4. Jueves");
			System.out.println("5. Viernes");
			System.out.println("Seleccione una opcion:");
			opciondia = bufEntrada.readLine();
			switch (opciondia) {
			case "1":
				diabuscado = 1;
				diavalido = true;
				break;
			case "2":
				diabuscado = 2;
				diavalido = true;
				break;
			case "3":
				diabuscado = 3;
				diavalido = true;
				break;
			case "4":
				diabuscado = 4;
				diavalido = true;
				break;
			case "5":
				diabuscado = 5;
				diavalido = true;
				break;
			default:
				System.out.println("Dia invalido. Intente nuevamente.");
			}
		} while (diavalido!=true);
		// ===================== HORARIO =====================
		bloquevalido = false;
		do {
			System.out.println("");
			System.out.println("===== SELECCIONE EL HORARIO =====");
			System.out.println("1. De 14:00 a 16:00");
			System.out.println("2. De 16:00 a 18:00");
			System.out.println("3. De 19:00 a 21:00");
			System.out.println("Seleccione una opcion:");
			opcionbloque = bufEntrada.readLine();
			switch (opcionbloque) {
			case "1":
				bloquebuscado = 1;
				bloquevalido = true;
				break;
			case "2":
				bloquebuscado = 2;
				bloquevalido = true;
				break;
			case "3":
				bloquebuscado = 3;
				bloquevalido = true;
				break;
			default:
				System.out.println("Horario invalido. Intente nuevamente.");
			}
		} while (bloquevalido!=true);
		// Convertir el dia y el bloque en una columna de 0 a 14
		horariobuscado = (diabuscado-1)*3+(bloquebuscado-1);
		// ===================== MODALIDAD =====================
		modalidadvalida = false;
		do {
			System.out.println("");
			System.out.println("===== SELECCIONE LA MODALIDAD =====");
			System.out.println("1. Virtual");
			System.out.println("2. Presencial");
			System.out.println("Seleccione una opcion:");
			opcionmodalidad = bufEntrada.readLine();
			switch (opcionmodalidad) {
			case "1":
				modalidadbuscada = 1;
				modalidadvalida = true;
				break;
			case "2":
				modalidadbuscada = 2;
				modalidadvalida = true;
				break;
			default:
				System.out.println("Modalidad invalida. Intente nuevamente.");
			}
		} while (modalidadvalida!=true);
		// ===================== PRESUPUESTO =====================
		presupuestovalido = false;
		do {
			System.out.println("");
			System.out.println("Ingrese su presupuesto maximo por hora:");
			System.out.println("Utilice punto para los decimales. Ejemplo: 8.50");
			presupuestotexto = bufEntrada.readLine();
			if (esnumerodecimal(presupuestotexto)==true) {
				presupuestomaximo = Double.parseDouble(presupuestotexto);
				if (presupuestomaximo>0) {
					presupuestovalido = true;
				} else {
					System.out.println("El presupuesto debe ser mayor que cero.");
				}
			} else {
				System.out.println("Entrada invalida. Ingrese solamente numeros.");
			}
		} while (presupuestovalido!=true);
		return new double[]{modalidadbuscada, horariobuscado, presupuestomaximo};
	}

	// /REGISTRAR RESERVA
	public static int registrarreserva(int reservasent[][], double reservasreal[][], int numreservas, int posestudiante, int postutorelegido, int materiaseleccionada, int horariobuscado, int modalidadbuscada, int disponibilidad[][], int tutorent[][], double presupuestoestudiante, double costohora) throws IOException {
		int duracion;
		boolean duracionvalida;
		String opcionduracion;
		duracion = 0;
		duracionvalida = false;
		if (numreservas<100) {
			do {
				System.out.println("");
				System.out.println("===== DURACION DE LA TUTORIA =====");
				System.out.println("1. Una hora");
				System.out.println("2. Dos horas");
				System.out.println("0. Cancelar reserva");
				System.out.println("Seleccione la duracion:");
				opcionduracion = bufEntrada.readLine();
				switch (opcionduracion) {
				case "1":
					duracion = 1;
					duracionvalida = true;
					break;
				case "2":
					duracion = 2;
					duracionvalida = true;
					break;
				case "0":
					duracion = 0;
					duracionvalida = true;
					break;
				default:
					System.out.println("Opcion invalida. Ingrese 1, 2 o 0.");
				}
			} while (duracionvalida!=true);
			if (duracion>0) {
				// Datos enteros de la reserva
				reservasent[numreservas][0] = posestudiante;
				reservasent[numreservas][1] = postutorelegido;
				reservasent[numreservas][2] = materiaseleccionada;
				reservasent[numreservas][3] = horariobuscado;
				reservasent[numreservas][4] = modalidadbuscada;
				reservasent[numreservas][5] = duracion;
				// Datos reales de la reserva
				reservasreal[numreservas][0] = costohora;
				reservasreal[numreservas][1] = presupuestoestudiante;
				// Actualizar estadisticas del tutor
				tutorent[postutorelegido][2] = tutorent[postutorelegido][2]+1;
				tutorent[postutorelegido][3] = tutorent[postutorelegido][3]+duracion;
				// Ocupar el horario seleccionado
				disponibilidad[postutorelegido][horariobuscado] = 0;
				numreservas = numreservas+1;
				System.out.println("");
				System.out.println("Tutoria reservada correctamente.");
				System.out.println("Duracion: "+duracion+" hora(s).");
				System.out.println("Costo por hora: $"+costohora);
				System.out.println("Costo total: $"+(costohora*duracion));
			} else {
				System.out.println("La reserva fue cancelada.");
			}
		} else {
			System.out.println("No hay espacio para registrar mas reservas.");
		}
		return numreservas;
	}

	// /VER MIS TUTORIAS ESTUDIANTE
	public static void vermistutorias(String tutorcad[][], int reservasent[][], double reservasreal[][], int numreservas, int posestudiante) {
		int codigohorario;
		int codigomateria;
		int codigomodalidad;
		double costohora;
		double costototal;
		double diferencia;
		boolean encontrado;
		int i;
		String nombrehorario;
		String nombremateria;
		String nombremodalidad;
		int postutorreserva;
		double presupuestomaximo;
		encontrado = false;
		System.out.println("");
		System.out.println("===== MIS TUTORIAS =====");
		if (numreservas==0) {
			System.out.println("Todavia no existen tutorias reservadas.");
		} else {
			for (i=0; i<=numreservas-1; ++i) {
				if (reservasent[i][0]==posestudiante) {
					postutorreserva = reservasent[i][1];
					codigomateria = reservasent[i][2];
					codigohorario = reservasent[i][3];
					codigomodalidad = reservasent[i][4];
					costohora = reservasreal[i][0];
					presupuestomaximo = reservasreal[i][1];
					costototal = costohora*reservasent[i][5];
					diferencia = presupuestomaximo-costohora;
					switch (codigomateria) {
					case 1:
						nombremateria = "Algebra";
						break;
					case 2:
						nombremateria = "Fisica";
						break;
					case 3:
						nombremateria = "Calculo";
						break;
					case 4:
						nombremateria = "Programacion";
						break;
					case 5:
						nombremateria = "Estadistica";
						break;
					default:
						nombremateria = "Sin configurar";
					}
					switch (codigomodalidad) {
					case 1:
						nombremodalidad = "Virtual";
						break;
					case 2:
						nombremodalidad = "Presencial";
						break;
					default:
						nombremodalidad = "Sin configurar";
					}
					switch (codigohorario) {
					case 0:
						nombrehorario = "Lunes de 14:00 a 16:00";
						break;
					case 1:
						nombrehorario = "Lunes de 16:00 a 18:00";
						break;
					case 2:
						nombrehorario = "Lunes de 19:00 a 21:00";
						break;
					case 3:
						nombrehorario = "Martes de 14:00 a 16:00";
						break;
					case 4:
						nombrehorario = "Martes de 16:00 a 18:00";
						break;
					case 5:
						nombrehorario = "Martes de 19:00 a 21:00";
						break;
					case 6:
						nombrehorario = "Miercoles de 14:00 a 16:00";
						break;
					case 7:
						nombrehorario = "Miercoles de 16:00 a 18:00";
						break;
					case 8:
						nombrehorario = "Miercoles de 19:00 a 21:00";
						break;
					case 9:
						nombrehorario = "Jueves de 14:00 a 16:00";
						break;
					case 10:
						nombrehorario = "Jueves de 16:00 a 18:00";
						break;
					case 11:
						nombrehorario = "Jueves de 19:00 a 21:00";
						break;
					case 12:
						nombrehorario = "Viernes de 14:00 a 16:00";
						break;
					case 13:
						nombrehorario = "Viernes de 16:00 a 18:00";
						break;
					case 14:
						nombrehorario = "Viernes de 19:00 a 21:00";
						break;
					default:
						nombrehorario = "Sin configurar";
					}
					System.out.println("");
					System.out.println("========== TUTORIA "+(i+1)+" ==========");
					System.out.println("Tutor: "+tutorcad[postutorreserva][0]);
					System.out.println("Materia: "+nombremateria);
					System.out.println("Dia y horario: "+nombrehorario);
					System.out.println("Modalidad: "+nombremodalidad);
					System.out.println("Duracion: "+reservasent[i][5]+" hora(s)");
					System.out.println("Costo por hora: $"+costohora);
					System.out.println("Presupuesto maximo por hora: $"+presupuestomaximo);
					if (diferencia>=0) {
						System.out.println("Diferencia disponible por hora: $"+diferencia);
					} else {
						System.out.println("Supera el presupuesto por hora en: $"+(costohora-presupuestomaximo));
					}
					System.out.println("COSTO TOTAL: $"+costototal);
					encontrado = true;
				}
			}
			if (encontrado==false) {
				System.out.println("No tiene tutorias reservadas actualmente.");
			}
		}
	}

	// /FILTRAR
	public static int filtrartutorespormateria(int tutorent[][], int numtutores, int materiabuscada, int coincidencias[]) {
		int i;
		int cantidad;
		cantidad = 0;
		for (i=0; i<=numtutores-1; ++i) {
			if (tutorent[i][0]==materiabuscada) {
				coincidencias[cantidad] = i;
				cantidad = cantidad+1;
			}
		}
		return cantidad;
	}

	// /MOSTRAR PAGINAS DE TUTORES
	public static void mostrarpaginatutores(String tutorcad[][], int tutorent[][], double tutorreal[][], int coincidencias[], int cantidad, int pagina) {
		int finpagina;
		int i;
		int inicio;
		String nombremateria;
		String nombremodalidad;
		int postutor;
		inicio = pagina*5;
		finpagina = inicio+4;
		if (finpagina>=cantidad) {
			finpagina = cantidad-1;
		}
		System.out.println("");
		System.out.println("===== TUTORES DISPONIBLES =====");
		System.out.println("Pagina "+(pagina+1));
		if (cantidad>0) {
			for (i=inicio; i<=finpagina; ++i) {
				postutor = coincidencias[i];
				switch (tutorent[postutor][0]) {
				case 1:
					nombremateria = "Algebra";
					break;
				case 2:
					nombremateria = "Fisica";
					break;
				case 3:
					nombremateria = "Calculo";
					break;
				case 4:
					nombremateria = "Programacion";
					break;
				case 5:
					nombremateria = "Estadistica";
					break;
				default:
					nombremateria = "Sin configurar";
				}
				switch (tutorent[postutor][1]) {
				case 1:
					nombremodalidad = "Virtual";
					break;
				case 2:
					nombremodalidad = "Presencial";
					break;
				default:
					nombremodalidad = "Sin configurar";
				}
				System.out.println("");
				System.out.println((i-inicio+1)+". "+tutorcad[postutor][0]);
				System.out.println("   Materia: "+nombremateria);
				System.out.println("   Modalidad: "+nombremodalidad);
				System.out.println("   Costo por hora: $"+tutorreal[postutor][0]);
			}
		} else {
			System.out.println("No existen tutores para la materia seleccionada.");
		}
	}

	// /ELEGIR TUTOR DIRECTAMENTE
	public static int elegirtutordirectamente(String tutorcad[][], int tutorent[][], double tutorreal[][], int disponibilidad[][], int numtutores, int reservasent[][], double reservasreal[][], int numreservas, int posestudiante) throws IOException {
		int cantidad;
		int coincidencias[];
		int horarioelegido;
		int indiceelegido;
		int materiabuscada;
		boolean materiavalida;
		int modalidadseleccionada;
		String opcionmateria;
		int opcionnumerica;
		String opciontexto;
		int pagina;
		int postutorelegido;
		boolean regresar;
		boolean terminar;
		coincidencias = new int[20];
		postutorelegido = -1;
		materiabuscada = 0;
		cantidad = 0;
		materiavalida = false;
		regresar = false;
		// ===================== SELECCIONAR MATERIA =====================
		do {
			System.out.println("");
			System.out.println("===== ELEGIR TUTOR DIRECTAMENTE =====");
			System.out.println("1. Algebra");
			System.out.println("2. Fisica");
			System.out.println("3. Calculo");
			System.out.println("4. Programacion");
			System.out.println("5. Estadistica");
			System.out.println("0. Regresar");
			System.out.println("Seleccione una materia:");
			opcionmateria = bufEntrada.readLine();
			switch (opcionmateria) {
			case "1":
				materiabuscada = 1;
				materiavalida = true;
				break;
			case "2":
				materiabuscada = 2;
				materiavalida = true;
				break;
			case "3":
				materiabuscada = 3;
				materiavalida = true;
				break;
			case "4":
				materiabuscada = 4;
				materiavalida = true;
				break;
			case "5":
				materiabuscada = 5;
				materiavalida = true;
				break;
			case "0":
				regresar = true;
				materiavalida = true;
				break;
			default:
				System.out.println("Materia invalida. Intente nuevamente.");
			}
		} while (materiavalida!=true);
		// ===================== FILTRAR TUTORES =====================
		if (regresar==false) {
			cantidad = filtrartutorespormateria(tutorent, numtutores, materiabuscada, coincidencias);
			if (cantidad>0) {
				pagina = 0;
				terminar = false;
				// ===================== PAGINACION =====================
				do {
					mostrarpaginatutores(tutorcad, tutorent, tutorreal, coincidencias, cantidad, pagina);
					System.out.println("");
					System.out.println("Seleccione un tutor del 1 al 5");
					System.out.println("S. Siguiente pagina");
					System.out.println("A. Pagina anterior");
					System.out.println("0. Regresar");
					opciontexto = bufEntrada.readLine();
					opcionnumerica = -1;
					switch (opciontexto) {
					case "S":
						if ((pagina+1)*5<cantidad) {
							pagina = pagina+1;
						} else {
							System.out.println("Ya esta en la ultima pagina.");
						}
						break;
					case "s":
						if ((pagina+1)*5<cantidad) {
							pagina = pagina+1;
						} else {
							System.out.println("Ya esta en la ultima pagina.");
						}
						break;
					case "A":
						if (pagina>0) {
							pagina = pagina-1;
						} else {
							System.out.println("Ya esta en la primera pagina.");
						}
						break;
					case "a":
						if (pagina>0) {
							pagina = pagina-1;
						} else {
							System.out.println("Ya esta en la primera pagina.");
						}
						break;
					case "0":
						regresar = true;
						terminar = true;
						break;
					case "1":
						opcionnumerica = 1;
						break;
					case "2":
						opcionnumerica = 2;
						break;
					case "3":
						opcionnumerica = 3;
						break;
					case "4":
						opcionnumerica = 4;
						break;
					case "5":
						opcionnumerica = 5;
						break;
					default:
						System.out.println("Opcion invalida. Intente nuevamente.");
					}
					// Comprobar si el numero corresponde a un tutor mostrado
					if (opcionnumerica!=-1) {
						indiceelegido = pagina*5+(opcionnumerica-1);
						if (indiceelegido<cantidad) {
							postutorelegido = coincidencias[indiceelegido];
							terminar = true;
						} else {
							System.out.println("Ese numero no corresponde a un tutor mostrado.");
						}
					}
				} while (terminar!=true);
				// ===================== SELECCIONAR HORARIO =====================
				if (regresar==false) {
					System.out.println("");
					System.out.println("Tutor seleccionado: "+tutorcad[postutorelegido][0]);
					System.out.println("Costo por hora: $"+tutorreal[postutorelegido][0]);
					horarioelegido = seleccionarhorariotutor(disponibilidad, postutorelegido);
					// ===================== REGISTRAR RESERVA =====================
					if (horarioelegido!=-1) {
						modalidadseleccionada = tutorent[postutorelegido][1];
						numreservas = registrarreserva(reservasent, reservasreal, numreservas, posestudiante, postutorelegido, materiabuscada, horarioelegido, modalidadseleccionada, disponibilidad, tutorent, tutorreal[postutorelegido][0], tutorreal[postutorelegido][0]);
					} else {
						System.out.println("No se registro ninguna tutoria.");
					}
				} else {
					System.out.println("Regresando al menu del estudiante...");
				}
			} else {
				System.out.println("");
				System.out.println("No existen tutores registrados para esa materia.");
			}
		} else {
			System.out.println("Regresando al menu del estudiante...");
		}
		return numreservas;
	}

	// /SELECCIONAR HORARIO RESERVA
	public static int seleccionarhorariotutor(int disponibilidad[][], int postutorelegido) throws IOException {
		boolean hayhorarios;
		int i;
		int indicehorario;
		String opcionhorario;
		boolean opcionvalida;
		int horarioelegido;
		hayhorarios = false;
		horarioelegido = -1;
		System.out.println("");
		System.out.println("===== HORARIOS DISPONIBLES =====");
		for (i=0; i<=14; ++i) {
			if (disponibilidad[postutorelegido][i]==1) {
				switch (i) {
				case 0:
					System.out.println("1. Lunes de 14:00 a 16:00");
					break;
				case 1:
					System.out.println("2. Lunes de 16:00 a 18:00");
					break;
				case 2:
					System.out.println("3. Lunes de 19:00 a 21:00");
					break;
				case 3:
					System.out.println("4. Martes de 14:00 a 16:00");
					break;
				case 4:
					System.out.println("5. Martes de 16:00 a 18:00");
					break;
				case 5:
					System.out.println("6. Martes de 19:00 a 21:00");
					break;
				case 6:
					System.out.println("7. Miercoles de 14:00 a 16:00");
					break;
				case 7:
					System.out.println("8. Miercoles de 16:00 a 18:00");
					break;
				case 8:
					System.out.println("9. Miercoles de 19:00 a 21:00");
					break;
				case 9:
					System.out.println("10. Jueves de 14:00 a 16:00");
					break;
				case 10:
					System.out.println("11. Jueves de 16:00 a 18:00");
					break;
				case 11:
					System.out.println("12. Jueves de 19:00 a 21:00");
					break;
				case 12:
					System.out.println("13. Viernes de 14:00 a 16:00");
					break;
				case 13:
					System.out.println("14. Viernes de 16:00 a 18:00");
					break;
				case 14:
					System.out.println("15. Viernes de 19:00 a 21:00");
					break;
				}
				hayhorarios = true;
			}
		}
		if (hayhorarios==true) {
			System.out.println("0. Regresar");
			opcionvalida = false;
			do {
				System.out.println("Seleccione un horario disponible:");
				opcionhorario = bufEntrada.readLine();
				indicehorario = -2;
				switch (opcionhorario) {
				case "0":
					horarioelegido = -1;
					opcionvalida = true;
					break;
				case "1":
					indicehorario = 0;
					break;
				case "2":
					indicehorario = 1;
					break;
				case "3":
					indicehorario = 2;
					break;
				case "4":
					indicehorario = 3;
					break;
				case "5":
					indicehorario = 4;
					break;
				case "6":
					indicehorario = 5;
					break;
				case "7":
					indicehorario = 6;
					break;
				case "8":
					indicehorario = 7;
					break;
				case "9":
					indicehorario = 8;
					break;
				case "10":
					indicehorario = 9;
					break;
				case "11":
					indicehorario = 10;
					break;
				case "12":
					indicehorario = 11;
					break;
				case "13":
					indicehorario = 12;
					break;
				case "14":
					indicehorario = 13;
					break;
				case "15":
					indicehorario = 14;
					break;
				default:
					System.out.println("Opcion invalida. Intente nuevamente.");
				}
				if (indicehorario>=0) {
					if (disponibilidad[postutorelegido][indicehorario]==1) {
						horarioelegido = indicehorario;
						opcionvalida = true;
					} else {
						System.out.println("Ese horario no esta disponible para el tutor.");
					}
				}
			} while (opcionvalida!=true);
		} else {
			System.out.println("El tutor seleccionado no tiene horarios disponibles.");
		}
		return horarioelegido;
	}

	// /RANKING TUTORES
	public static void verrankingtutores(String tutorcad[][], int tutorent[][], int numtutores) {
		int asesorias[];
		int auxiliar;
		int cantidadmostrar;
		int i;
		int j;
		String nombremateria;
		int posiciones[];
		double promediohoras;
		posiciones = new int[20];
		asesorias = new int[20];
		if (numtutores>0) {
			// Copiar posiciones y cantidad de asesorias
			for (i=0; i<=numtutores-1; ++i) {
				posiciones[i] = i;
				asesorias[i] = tutorent[i][2];
			}
			// Ordenar de mayor a menor
			if (numtutores>1) {
				for (i=0; i<=numtutores-2; ++i) {
					for (j=0; j<=numtutores-2-i; ++j) {
						if (asesorias[j]<asesorias[j+1]) {
							auxiliar = asesorias[j];
							asesorias[j] = asesorias[j+1];
							asesorias[j+1] = auxiliar;
							auxiliar = posiciones[j];
							posiciones[j] = posiciones[j+1];
							posiciones[j+1] = auxiliar;
						}
					}
				}
			}
			// Mostrar solamente los tres primeros
			if (numtutores>3) {
				cantidadmostrar = 3;
			} else {
				cantidadmostrar = numtutores;
			}
			System.out.println("");
			System.out.println("===== RANKING DE TUTORES =====");
			for (i=0; i<=cantidadmostrar-1; ++i) {
				switch (tutorent[posiciones[i]][0]) {
				case 1:
					nombremateria = "Algebra";
					break;
				case 2:
					nombremateria = "Fisica";
					break;
				case 3:
					nombremateria = "Calculo";
					break;
				case 4:
					nombremateria = "Programacion";
					break;
				case 5:
					nombremateria = "Estadistica";
					break;
				default:
					nombremateria = "Sin configurar";
				}
				promediohoras = calcularpromediohorastutor(tutorent, posiciones[i]);
				System.out.println("");
				System.out.println((i+1)+". "+tutorcad[posiciones[i]][0]);
				System.out.println("   Materia: "+nombremateria);
				System.out.println("   Asesorias realizadas: "+tutorent[posiciones[i]][2]);
				System.out.println("   Horas impartidas: "+tutorent[posiciones[i]][3]);
				System.out.println("   Promedio de horas por asesoria: "+promediohoras);
			}
		} else {
			System.out.println("");
			System.out.println("No existen tutores registrados.");
		}
	}

	// /VER PORCENTAJE
	public static void verporcentajeatencion(int numestudiantes, int reservasent[][], int numreservas) {
		boolean atendido;
		int estudiantesatendidos;
		int estudiantesnoatendidos;
		int i;
		int j;
		double porcentajeatendidos;
		double porcentajenoatendidos;
		estudiantesatendidos = 0;
		estudiantesnoatendidos = 0;
		if (numestudiantes>0) {
			for (i=0; i<=numestudiantes-1; ++i) {
				atendido = false;
				if (numreservas>0) {
					for (j=0; j<=numreservas-1; ++j) {
						if (reservasent[j][0]==i) {
							atendido = true;
						}
					}
				}
				if (atendido==true) {
					estudiantesatendidos = estudiantesatendidos+1;
				} else {
					estudiantesnoatendidos = estudiantesnoatendidos+1;
				}
			}
			porcentajeatendidos = (estudiantesatendidos*100.0)/numestudiantes;
			porcentajenoatendidos = (estudiantesnoatendidos*100.0)/numestudiantes;
			porcentajeatendidos = Math.round(porcentajeatendidos*100)/100.0;
			porcentajenoatendidos = Math.round(porcentajenoatendidos*100)/100.0;
			System.out.println("");
			System.out.println("===== PORCENTAJE DE ATENCION =====");
			System.out.println("Estudiantes registrados: "+numestudiantes);
			System.out.println("Estudiantes con tutorias: "+estudiantesatendidos);
			System.out.println("Estudiantes sin tutorias: "+estudiantesnoatendidos);
			System.out.println("Porcentaje atendido: "+porcentajeatendidos+"%");
			System.out.println("Porcentaje no atendido: "+porcentajenoatendidos+"%");
		} else {
			System.out.println("");
			System.out.println("No existen estudiantes registrados.");
		}
	}

	public static void main(String args[]) throws IOException {
		int disponibilidad[][];
		String estudiantecad[][];
		int numestudiantes;
		int numreservas;
		int numtutores;
		String opcionprincipal;
		int reservasent[][];
		double reservasreal[][];
		int totalasesorias;
		String tutorcad[][];
		int tutorent[][];
		double tutorreal[][];
		// declaramos las matrices que almacenarán la información de tutores y estudiantes
		// estos seran nuestros contadores
		// en este definimos nuestra funcion
		tutorcad = new String[20][3];
		tutorent = new int[20][4];
		// las matrices de tipo Entero almacenarán códigos, contadores y horas
		tutorreal = new double[20][1];
		estudiantecad = new String[20][3];
		// las matrices de tipo Cadena almacenarán nombres, usuarios y contraseñas;
		disponibilidad = new int[20][15];
		reservasent = new int[100][6];
		reservasreal = new double[100][2];
		inicializardisponibilidad(disponibilidad);
		numtutores = 0;
		numestudiantes = 0;
		// TUTORES
		// Aqui van solo la tipo cadena
		tutorcad[0][0] = "Ana Vera";
		// aqui va su nombre real
		tutorcad[0][1] = "ana";
		// aqui irà su usuario
		tutorcad[0][2] = "123";
		// esta es su contraseña
		tutorcad[1][0] = "Carlos Mendoza";
		tutorcad[1][1] = "carlos";
		tutorcad[1][2] = "234";
		tutorcad[2][0] = "Maria Torres";
		tutorcad[2][1] = "maria";
		tutorcad[2][2] = "1234";
		tutorcad[3][0] = "Jose Ramirez";
		tutorcad[3][1] = "jose";
		tutorcad[3][2] = "1234";
		tutorcad[4][0] = "Luis Castro";
		tutorcad[4][1] = "luis";
		tutorcad[4][2] = "1234";
		tutorcad[5][0] = "Diana Suarez";
		tutorcad[5][1] = "diana";
		tutorcad[5][2] = "1234";
		tutorcad[6][0] = "Pedro Flores";
		tutorcad[6][1] = "pedro";
		tutorcad[6][2] = "1234";
		tutorcad[7][0] = "Karla Ochoa";
		tutorcad[7][1] = "karla";
		tutorcad[7][2] = "1234";
		tutorcad[8][0] = "Andres Leon";
		tutorcad[8][1] = "andres";
		tutorcad[8][2] = "1234";
		tutorcad[9][0] = "Sofia Rios";
		tutorcad[9][1] = "sofia";
		tutorcad[9][2] = "1234";
		// Aqui van tipo entero
		tutorent[0][0] = 4;
		// materia
		tutorent[0][1] = 1;
		// modalidad
		tutorent[0][2] = 6;
		// numero de asesorias
		tutorent[0][3] = 12;
		// horas trabajdas
		tutorent[1][0] = 1;
		tutorent[1][1] = 1;
		tutorent[1][2] = 4;
		tutorent[1][3] = 8;
		tutorent[2][0] = 2;
		tutorent[2][1] = 2;
		tutorent[2][2] = 5;
		tutorent[2][3] = 10;
		tutorent[3][0] = 3;
		tutorent[3][1] = 1;
		tutorent[3][2] = 3;
		tutorent[3][3] = 6;
		tutorent[4][0] = 5;
		tutorent[4][1] = 2;
		tutorent[4][2] = 2;
		tutorent[4][3] = 4;
		tutorent[5][0] = 1;
		tutorent[5][1] = 2;
		tutorent[5][2] = 5;
		tutorent[5][3] = 10;
		tutorent[6][0] = 4;
		tutorent[6][1] = 1;
		tutorent[6][2] = 7;
		tutorent[6][3] = 14;
		tutorent[7][0] = 2;
		tutorent[7][1] = 1;
		tutorent[7][2] = 4;
		tutorent[7][3] = 8;
		tutorent[8][0] = 3;
		tutorent[8][1] = 2;
		tutorent[8][2] = 6;
		tutorent[8][3] = 12;
		tutorent[9][0] = 5;
		tutorent[9][1] = 1;
		tutorent[9][2] = 8;
		tutorent[9][3] = 16;
		numtutores = 10;
		totalasesorias = calculartotalasesorias(tutorent, numtutores);
		// Aqui se guardan los horas que tiene disponibles
		disponibilidad[0][0] = 1;
		disponibilidad[0][4] = 1;
		disponibilidad[0][8] = 1;
		disponibilidad[1][1] = 1;
		disponibilidad[1][6] = 1;
		disponibilidad[1][10] = 1;
		disponibilidad[2][2] = 1;
		disponibilidad[2][5] = 1;
		disponibilidad[2][12] = 1;
		disponibilidad[3][3] = 1;
		disponibilidad[3][7] = 1;
		disponibilidad[3][14] = 1;
		disponibilidad[4][0] = 1;
		disponibilidad[4][9] = 1;
		disponibilidad[4][13] = 1;
		disponibilidad[5][1] = 1;
		disponibilidad[5][5] = 1;
		disponibilidad[5][11] = 1;
		disponibilidad[6][2] = 1;
		disponibilidad[6][6] = 1;
		disponibilidad[6][12] = 1;
		disponibilidad[7][3] = 1;
		disponibilidad[7][8] = 1;
		disponibilidad[7][10] = 1;
		disponibilidad[8][4] = 1;
		disponibilidad[8][9] = 1;
		disponibilidad[8][14] = 1;
		disponibilidad[9][0] = 1;
		disponibilidad[9][7] = 1;
		disponibilidad[9][13] = 1;
		// Aqui van tipo real
		tutorreal[0][0] = 12.50;
		// costo por hora
		tutorreal[1][0] = 8.00;
		tutorreal[2][0] = 10.50;
		tutorreal[3][0] = 7.00;
		tutorreal[4][0] = 6.50;
		tutorreal[5][0] = 9.00;
		tutorreal[6][0] = 15.00;
		tutorreal[7][0] = 8.50;
		tutorreal[8][0] = 11.00;
		tutorreal[9][0] = 5.50;
		// ESTUDIANTES
		estudiantecad[0][0] = "Pedro Valencia";
		estudiantecad[0][1] = "pedro";
		estudiantecad[0][2] = "456";
		estudiantecad[1][0] = "Camila Diaz";
		estudiantecad[1][1] = "camila";
		estudiantecad[1][2] = "1234";
		estudiantecad[2][0] = "Diego Salinas";
		estudiantecad[2][1] = "diego";
		estudiantecad[2][2] = "2345";
		estudiantecad[3][0] = "Erika Molina";
		estudiantecad[3][1] = "erika";
		estudiantecad[3][2] = "3456";
		estudiantecad[4][0] = "Franco Ibarra";
		estudiantecad[4][1] = "franco";
		estudiantecad[4][2] = "4567";
		estudiantecad[5][0] = "Gabriela Nunez";
		estudiantecad[5][1] = "gabriela";
		estudiantecad[5][2] = "5678";
		estudiantecad[6][0] = "Hector Paredes";
		estudiantecad[6][1] = "hector";
		estudiantecad[6][2] = "6789";
		estudiantecad[7][0] = "Ivonne Chavez";
		estudiantecad[7][1] = "ivonne";
		estudiantecad[7][2] = "7890";
		estudiantecad[8][0] = "Jonathan Vega";
		estudiantecad[8][1] = "jonathan";
		estudiantecad[8][2] = "8901";
		estudiantecad[9][0] = "Karina Espin";
		estudiantecad[9][1] = "karina";
		estudiantecad[9][2] = "9012";
		numestudiantes = 10;
		numreservas = 0;
		do {
			System.out.println("");
			System.out.println("========== NEXUSPP ==========");
			System.out.println("1. Registrar estudiante");
			System.out.println("2. Registrar tutor");
			System.out.println("3. Iniciar sesion como estudiante");
			System.out.println("4. Iniciar sesion como tutor");
			System.out.println("5. Ver ranking");
			System.out.println("0. Salir");
			System.out.println("Seleccione una opcion:");
			opcionprincipal = bufEntrada.readLine();
			switch (opcionprincipal) {
			case "1":
				numestudiantes = registrarestudiante(estudiantecad, numestudiantes);
				break;
			case "2":
				numtutores = registrartutor(tutorcad, numtutores);
				break;
			case "3":
				numreservas = iniciarsesionestudiante(estudiantecad, tutorcad, tutorent, tutorreal, disponibilidad, reservasent, reservasreal, numreservas, numestudiantes, numtutores);
				break;
			case "4":
				iniciarsesiontutor(tutorcad, estudiantecad, tutorent, tutorreal, disponibilidad, reservasent, numreservas, numtutores);
				break;
			case "5":
				verrankingtutores(tutorcad, tutorent, numtutores);
				verporcentajeatencion(numestudiantes, reservasent, numreservas);
				break;
			case "0":
				System.out.println("Gracias por utilizar NEXUSPP :)");
				break;
			default:
				System.out.println("Opcion invalida. Intente nuevamente.");
			}
		} while (!opcionprincipal.equals("0"));
		System.out.println("");
	}

}


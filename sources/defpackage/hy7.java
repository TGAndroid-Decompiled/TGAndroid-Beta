package defpackage;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.logging.Level;
public final class hy7 implements Runnable {
    public final InputStream a;
    public final Socket b;
    public final py7 c;

    public hy7(py7 py7Var, InputStream inputStream, Socket socket) {
        this.c = py7Var;
        this.a = inputStream;
        this.b = socket;
    }

    @Override
    public final void run() {
        OutputStream outputStream;
        InputStream inputStream = this.a;
        py7 py7Var = this.c;
        Socket socket = this.b;
        OutputStream outputStream2 = null;
        try {
            try {
                outputStream = socket.getOutputStream();
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            ly7 ly7Var = new ly7(py7Var, new ky7((byte) 0), this.a, outputStream, socket.getInetAddress());
            while (!socket.isClosed()) {
                ly7Var.c();
            }
            py7.c(outputStream);
        } catch (Exception e2) {
            e = e2;
            outputStream2 = outputStream;
            if ((!(e instanceof SocketException) || !"NanoHttpd Shutdown".equals(e.getMessage())) && !(e instanceof SocketTimeoutException)) {
                py7.d.log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", (Throwable) e);
            }
            py7.c(outputStream2);
            py7.c(inputStream);
            py7.c(socket);
            ((List) py7Var.c.c).remove(this);
        } catch (Throwable th2) {
            th = th2;
            outputStream2 = outputStream;
            py7.c(outputStream2);
            py7.c(inputStream);
            py7.c(socket);
            ((List) py7Var.c.c).remove(this);
            throw th;
        }
        py7.c(inputStream);
        py7.c(socket);
        ((List) py7Var.c.c).remove(this);
    }
}

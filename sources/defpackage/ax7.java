package defpackage;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.logging.Level;
public final class ax7 implements Runnable {
    public final InputStream a;
    public final Socket b;
    public final hx7 c;

    public ax7(hx7 hx7Var, InputStream inputStream, Socket socket) {
        this.c = hx7Var;
        this.a = inputStream;
        this.b = socket;
    }

    @Override
    public final void run() {
        OutputStream outputStream;
        InputStream inputStream = this.a;
        hx7 hx7Var = this.c;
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
            dx7 dx7Var = new dx7(hx7Var, new dl2((byte) 2), this.a, outputStream, socket.getInetAddress());
            while (!socket.isClosed()) {
                dx7Var.c();
            }
            hx7.c(outputStream);
        } catch (Exception e2) {
            e = e2;
            outputStream2 = outputStream;
            if ((!(e instanceof SocketException) || !"NanoHttpd Shutdown".equals(e.getMessage())) && !(e instanceof SocketTimeoutException)) {
                hx7.d.log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", (Throwable) e);
            }
            hx7.c(outputStream2);
            hx7.c(inputStream);
            hx7.c(socket);
            ((List) hx7Var.c.c).remove(this);
        } catch (Throwable th2) {
            th = th2;
            outputStream2 = outputStream;
            hx7.c(outputStream2);
            hx7.c(inputStream);
            hx7.c(socket);
            ((List) hx7Var.c.c).remove(this);
            throw th;
        }
        hx7.c(inputStream);
        hx7.c(socket);
        ((List) hx7Var.c.c).remove(this);
    }
}

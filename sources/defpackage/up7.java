package defpackage;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.logging.Level;
public final class up7 implements Runnable {
    public final InputStream a;
    public final Socket b;
    public final cq7 c;

    public up7(cq7 cq7Var, InputStream inputStream, Socket socket) {
        this.c = cq7Var;
        this.a = inputStream;
        this.b = socket;
    }

    @Override
    public final void run() {
        OutputStream outputStream;
        InputStream inputStream = this.a;
        cq7 cq7Var = this.c;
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
            yp7 yp7Var = new yp7(cq7Var, new xp7((byte) 0), this.a, outputStream, socket.getInetAddress());
            while (!socket.isClosed()) {
                yp7Var.c();
            }
            cq7.c(outputStream);
        } catch (Exception e2) {
            e = e2;
            outputStream2 = outputStream;
            if ((!(e instanceof SocketException) || !"NanoHttpd Shutdown".equals(e.getMessage())) && !(e instanceof SocketTimeoutException)) {
                cq7.d.log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", (Throwable) e);
            }
            cq7.c(outputStream2);
            cq7.c(inputStream);
            cq7.c(socket);
            ((List) cq7Var.c.c).remove(this);
        } catch (Throwable th2) {
            th = th2;
            outputStream2 = outputStream;
            cq7.c(outputStream2);
            cq7.c(inputStream);
            cq7.c(socket);
            ((List) cq7Var.c.c).remove(this);
            throw th;
        }
        cq7.c(inputStream);
        cq7.c(socket);
        ((List) cq7Var.c.c).remove(this);
    }
}

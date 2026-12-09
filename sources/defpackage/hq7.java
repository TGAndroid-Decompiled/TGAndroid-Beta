package defpackage;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.logging.Level;
public final class hq7 implements Runnable {
    public final InputStream a;
    public final Socket b;
    public final pq7 c;

    public hq7(pq7 pq7Var, InputStream inputStream, Socket socket) {
        this.c = pq7Var;
        this.a = inputStream;
        this.b = socket;
    }

    @Override
    public final void run() {
        OutputStream outputStream;
        InputStream inputStream = this.a;
        pq7 pq7Var = this.c;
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
            lq7 lq7Var = new lq7(pq7Var, new kq7((byte) 0), this.a, outputStream, socket.getInetAddress());
            while (!socket.isClosed()) {
                lq7Var.c();
            }
            pq7.c(outputStream);
        } catch (Exception e2) {
            e = e2;
            outputStream2 = outputStream;
            if ((!(e instanceof SocketException) || !"NanoHttpd Shutdown".equals(e.getMessage())) && !(e instanceof SocketTimeoutException)) {
                pq7.d.log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", (Throwable) e);
            }
            pq7.c(outputStream2);
            pq7.c(inputStream);
            pq7.c(socket);
            ((List) pq7Var.c.c).remove(this);
        } catch (Throwable th2) {
            th = th2;
            outputStream2 = outputStream;
            pq7.c(outputStream2);
            pq7.c(inputStream);
            pq7.c(socket);
            ((List) pq7Var.c.c).remove(this);
            throw th;
        }
        pq7.c(inputStream);
        pq7.c(socket);
        ((List) pq7Var.c.c).remove(this);
    }
}

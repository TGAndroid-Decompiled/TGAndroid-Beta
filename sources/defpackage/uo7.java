package defpackage;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.logging.Level;
public final class uo7 implements Runnable {
    public final InputStream a;
    public final Socket b;
    public final bp7 c;

    public uo7(bp7 bp7Var, InputStream inputStream, Socket socket) {
        this.c = bp7Var;
        this.a = inputStream;
        this.b = socket;
    }

    @Override
    public final void run() {
        OutputStream outputStream;
        InputStream inputStream = this.a;
        bp7 bp7Var = this.c;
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
            xo7 xo7Var = new xo7(bp7Var, new fj2((byte) 2), this.a, outputStream, socket.getInetAddress());
            while (!socket.isClosed()) {
                xo7Var.c();
            }
            bp7.c(outputStream);
        } catch (Exception e2) {
            e = e2;
            outputStream2 = outputStream;
            if ((!(e instanceof SocketException) || !"NanoHttpd Shutdown".equals(e.getMessage())) && !(e instanceof SocketTimeoutException)) {
                bp7.d.log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", (Throwable) e);
            }
            bp7.c(outputStream2);
            bp7.c(inputStream);
            bp7.c(socket);
            ((List) bp7Var.c.c).remove(this);
        } catch (Throwable th2) {
            th = th2;
            outputStream2 = outputStream;
            bp7.c(outputStream2);
            bp7.c(inputStream);
            bp7.c(socket);
            ((List) bp7Var.c.c).remove(this);
            throw th;
        }
        bp7.c(inputStream);
        bp7.c(socket);
        ((List) bp7Var.c.c).remove(this);
    }
}

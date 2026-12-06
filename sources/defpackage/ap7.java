package defpackage;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.logging.Level;
public final class ap7 implements Runnable {
    public final InputStream a;
    public final Socket b;
    public final hp7 c;

    public ap7(hp7 hp7Var, InputStream inputStream, Socket socket) {
        this.c = hp7Var;
        this.a = inputStream;
        this.b = socket;
    }

    @Override
    public final void run() {
        OutputStream outputStream;
        InputStream inputStream = this.a;
        hp7 hp7Var = this.c;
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
            dp7 dp7Var = new dp7(hp7Var, new kj2((byte) 2), this.a, outputStream, socket.getInetAddress());
            while (!socket.isClosed()) {
                dp7Var.c();
            }
            hp7.c(outputStream);
        } catch (Exception e2) {
            e = e2;
            outputStream2 = outputStream;
            if ((!(e instanceof SocketException) || !"NanoHttpd Shutdown".equals(e.getMessage())) && !(e instanceof SocketTimeoutException)) {
                hp7.d.log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", (Throwable) e);
            }
            hp7.c(outputStream2);
            hp7.c(inputStream);
            hp7.c(socket);
            ((List) hp7Var.c.c).remove(this);
        } catch (Throwable th2) {
            th = th2;
            outputStream2 = outputStream;
            hp7.c(outputStream2);
            hp7.c(inputStream);
            hp7.c(socket);
            ((List) hp7Var.c.c).remove(this);
            throw th;
        }
        hp7.c(inputStream);
        hp7.c(socket);
        ((List) hp7Var.c.c).remove(this);
    }
}

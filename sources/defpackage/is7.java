package defpackage;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.logging.Level;
public final class is7 implements Runnable {
    public final InputStream a;
    public final Socket b;
    public final os7 c;

    public is7(os7 os7Var, InputStream inputStream, Socket socket) {
        this.c = os7Var;
        this.a = inputStream;
        this.b = socket;
    }

    @Override
    public final void run() {
        OutputStream outputStream;
        InputStream inputStream = this.a;
        os7 os7Var = this.c;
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
            u02 u02Var = new u02(os7Var, new ze4((byte) 1), this.a, outputStream, socket.getInetAddress());
            while (!socket.isClosed()) {
                u02Var.d();
            }
            os7.c(outputStream);
        } catch (Exception e2) {
            e = e2;
            outputStream2 = outputStream;
            if ((!(e instanceof SocketException) || !"NanoHttpd Shutdown".equals(e.getMessage())) && !(e instanceof SocketTimeoutException)) {
                os7.d.log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", (Throwable) e);
            }
            os7.c(outputStream2);
            os7.c(inputStream);
            os7.c(socket);
            ((List) os7Var.c.c).remove(this);
        } catch (Throwable th2) {
            th = th2;
            outputStream2 = outputStream;
            os7.c(outputStream2);
            os7.c(inputStream);
            os7.c(socket);
            ((List) os7Var.c.c).remove(this);
            throw th;
        }
        os7.c(inputStream);
        os7.c(socket);
        ((List) os7Var.c.c).remove(this);
    }
}

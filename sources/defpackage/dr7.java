package defpackage;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.logging.Level;
public final class dr7 implements Runnable {
    public final InputStream a;
    public final Socket b;
    public final jr7 c;

    public dr7(jr7 jr7Var, InputStream inputStream, Socket socket) {
        this.c = jr7Var;
        this.a = inputStream;
        this.b = socket;
    }

    @Override
    public final void run() {
        OutputStream outputStream;
        InputStream inputStream = this.a;
        jr7 jr7Var = this.c;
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
            t02 t02Var = new t02(jr7Var, new ye4((byte) 1), this.a, outputStream, socket.getInetAddress());
            while (!socket.isClosed()) {
                t02Var.d();
            }
            jr7.c(outputStream);
        } catch (Exception e2) {
            e = e2;
            outputStream2 = outputStream;
            if ((!(e instanceof SocketException) || !"NanoHttpd Shutdown".equals(e.getMessage())) && !(e instanceof SocketTimeoutException)) {
                jr7.d.log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", (Throwable) e);
            }
            jr7.c(outputStream2);
            jr7.c(inputStream);
            jr7.c(socket);
            ((List) jr7Var.c.c).remove(this);
        } catch (Throwable th2) {
            th = th2;
            outputStream2 = outputStream;
            jr7.c(outputStream2);
            jr7.c(inputStream);
            jr7.c(socket);
            ((List) jr7Var.c.c).remove(this);
            throw th;
        }
        jr7.c(inputStream);
        jr7.c(socket);
        ((List) jr7Var.c.c).remove(this);
    }
}

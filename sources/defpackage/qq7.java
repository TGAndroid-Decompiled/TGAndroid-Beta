package defpackage;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.logging.Level;
public final class qq7 implements Runnable {
    public final InputStream a;
    public final Socket b;
    public final yq7 c;

    public qq7(yq7 yq7Var, InputStream inputStream, Socket socket) {
        this.c = yq7Var;
        this.a = inputStream;
        this.b = socket;
    }

    @Override
    public final void run() {
        OutputStream outputStream;
        InputStream inputStream = this.a;
        yq7 yq7Var = this.c;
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
            uq7 uq7Var = new uq7(yq7Var, new tq7((byte) 0), this.a, outputStream, socket.getInetAddress());
            while (!socket.isClosed()) {
                uq7Var.c();
            }
            yq7.c(outputStream);
        } catch (Exception e2) {
            e = e2;
            outputStream2 = outputStream;
            if ((!(e instanceof SocketException) || !"NanoHttpd Shutdown".equals(e.getMessage())) && !(e instanceof SocketTimeoutException)) {
                yq7.d.log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", (Throwable) e);
            }
            yq7.c(outputStream2);
            yq7.c(inputStream);
            yq7.c(socket);
            ((List) yq7Var.c.c).remove(this);
        } catch (Throwable th2) {
            th = th2;
            outputStream2 = outputStream;
            yq7.c(outputStream2);
            yq7.c(inputStream);
            yq7.c(socket);
            ((List) yq7Var.c.c).remove(this);
            throw th;
        }
        yq7.c(inputStream);
        yq7.c(socket);
        ((List) yq7Var.c.c).remove(this);
    }
}

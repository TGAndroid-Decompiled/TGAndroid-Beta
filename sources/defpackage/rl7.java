package defpackage;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.logging.Level;
public final class rl7 implements Runnable {
    public final InputStream a;
    public final Socket b;
    public final yl7 c;

    public rl7(yl7 yl7Var, InputStream inputStream, Socket socket) {
        this.c = yl7Var;
        this.a = inputStream;
        this.b = socket;
    }

    @Override
    public final void run() {
        OutputStream outputStream;
        InputStream inputStream = this.a;
        yl7 yl7Var = this.c;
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
            ul7 ul7Var = new ul7(yl7Var, new fl4((byte) 1), this.a, outputStream, socket.getInetAddress());
            while (!socket.isClosed()) {
                ul7Var.c();
            }
            yl7.c(outputStream);
        } catch (Exception e2) {
            e = e2;
            outputStream2 = outputStream;
            if ((!(e instanceof SocketException) || !"NanoHttpd Shutdown".equals(e.getMessage())) && !(e instanceof SocketTimeoutException)) {
                yl7.d.log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", (Throwable) e);
            }
            yl7.c(outputStream2);
            yl7.c(inputStream);
            yl7.c(socket);
            ((List) yl7Var.c.c).remove(this);
        } catch (Throwable th2) {
            th = th2;
            outputStream2 = outputStream;
            yl7.c(outputStream2);
            yl7.c(inputStream);
            yl7.c(socket);
            ((List) yl7Var.c.c).remove(this);
            throw th;
        }
        yl7.c(inputStream);
        yl7.c(socket);
        ((List) yl7Var.c.c).remove(this);
    }
}

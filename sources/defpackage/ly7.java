package defpackage;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.logging.Level;
public final class ly7 implements Runnable {
    public final InputStream a;
    public final Socket b;
    public final sy7 c;

    public ly7(sy7 sy7Var, InputStream inputStream, Socket socket) {
        this.c = sy7Var;
        this.a = inputStream;
        this.b = socket;
    }

    @Override
    public final void run() {
        OutputStream outputStream;
        InputStream inputStream = this.a;
        sy7 sy7Var = this.c;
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
            oy7 oy7Var = new oy7(sy7Var, new gm2((byte) 2), this.a, outputStream, socket.getInetAddress());
            while (!socket.isClosed()) {
                oy7Var.c();
            }
            sy7.c(outputStream);
        } catch (Exception e2) {
            e = e2;
            outputStream2 = outputStream;
            if ((!(e instanceof SocketException) || !"NanoHttpd Shutdown".equals(e.getMessage())) && !(e instanceof SocketTimeoutException)) {
                sy7.d.log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", (Throwable) e);
            }
            sy7.c(outputStream2);
            sy7.c(inputStream);
            sy7.c(socket);
            ((List) sy7Var.c.c).remove(this);
        } catch (Throwable th2) {
            th = th2;
            outputStream2 = outputStream;
            sy7.c(outputStream2);
            sy7.c(inputStream);
            sy7.c(socket);
            ((List) sy7Var.c.c).remove(this);
            throw th;
        }
        sy7.c(inputStream);
        sy7.c(socket);
        ((List) sy7Var.c.c).remove(this);
    }
}

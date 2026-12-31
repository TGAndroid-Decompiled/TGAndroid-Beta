package defpackage;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.logging.Level;
public final class do7 implements Runnable {
    public final InputStream a;
    public final Socket b;
    public final io7 c;

    public do7(io7 io7Var, InputStream inputStream, Socket socket) {
        this.c = io7Var;
        this.a = inputStream;
        this.b = socket;
    }

    @Override
    public final void run() {
        OutputStream outputStream;
        InputStream inputStream = this.a;
        io7 io7Var = this.c;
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
            qz1 qz1Var = new qz1(io7Var, new pm4((byte) 1), this.a, outputStream, socket.getInetAddress());
            while (!socket.isClosed()) {
                qz1Var.d();
            }
            io7.c(outputStream);
        } catch (Exception e2) {
            e = e2;
            outputStream2 = outputStream;
            if ((!(e instanceof SocketException) || !"NanoHttpd Shutdown".equals(e.getMessage())) && !(e instanceof SocketTimeoutException)) {
                io7.d.log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", (Throwable) e);
            }
            io7.c(outputStream2);
            io7.c(inputStream);
            io7.c(socket);
            ((List) io7Var.c.c).remove(this);
        } catch (Throwable th2) {
            th = th2;
            outputStream2 = outputStream;
            io7.c(outputStream2);
            io7.c(inputStream);
            io7.c(socket);
            ((List) io7Var.c.c).remove(this);
            throw th;
        }
        io7.c(inputStream);
        io7.c(socket);
        ((List) io7Var.c.c).remove(this);
    }
}

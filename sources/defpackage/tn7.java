package defpackage;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.logging.Level;
public final class tn7 implements Runnable {
    public final InputStream a;
    public final Socket b;
    public final ao7 c;

    public tn7(ao7 ao7Var, InputStream inputStream, Socket socket) {
        this.c = ao7Var;
        this.a = inputStream;
        this.b = socket;
    }

    @Override
    public final void run() {
        OutputStream outputStream;
        InputStream inputStream = this.a;
        ao7 ao7Var = this.c;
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
            wn7 wn7Var = new wn7(ao7Var, new si2((byte) 2), this.a, outputStream, socket.getInetAddress());
            while (!socket.isClosed()) {
                wn7Var.c();
            }
            ao7.c(outputStream);
        } catch (Exception e2) {
            e = e2;
            outputStream2 = outputStream;
            if ((!(e instanceof SocketException) || !"NanoHttpd Shutdown".equals(e.getMessage())) && !(e instanceof SocketTimeoutException)) {
                ao7.d.log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", (Throwable) e);
            }
            ao7.c(outputStream2);
            ao7.c(inputStream);
            ao7.c(socket);
            ((List) ao7Var.c.c).remove(this);
        } catch (Throwable th2) {
            th = th2;
            outputStream2 = outputStream;
            ao7.c(outputStream2);
            ao7.c(inputStream);
            ao7.c(socket);
            ((List) ao7Var.c.c).remove(this);
            throw th;
        }
        ao7.c(inputStream);
        ao7.c(socket);
        ((List) ao7Var.c.c).remove(this);
    }
}

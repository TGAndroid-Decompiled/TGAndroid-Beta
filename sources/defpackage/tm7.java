package defpackage;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.logging.Level;
public final class tm7 implements Runnable {
    public final InputStream a;
    public final Socket b;
    public final an7 c;

    public tm7(an7 an7Var, InputStream inputStream, Socket socket) {
        this.c = an7Var;
        this.a = inputStream;
        this.b = socket;
    }

    @Override
    public final void run() {
        OutputStream outputStream;
        InputStream inputStream = this.a;
        an7 an7Var = this.c;
        Socket socket = this.b;
        OutputStream outputStream2 = null;
        try {
            try {
                outputStream = socket.getOutputStream();
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            wm7 wm7Var = new wm7(an7Var, new yj3((byte) 22), this.a, outputStream, socket.getInetAddress());
            while (!socket.isClosed()) {
                wm7Var.c();
            }
            an7.c(outputStream);
        } catch (Exception e2) {
            e = e2;
            outputStream2 = outputStream;
            if ((!(e instanceof SocketException) || !"NanoHttpd Shutdown".equals(e.getMessage())) && !(e instanceof SocketTimeoutException)) {
                an7.d.log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", (Throwable) e);
            }
            an7.c(outputStream2);
            an7.c(inputStream);
            an7.c(socket);
            ((List) an7Var.c.c).remove(this);
        } catch (Throwable th2) {
            th = th2;
            outputStream2 = outputStream;
            an7.c(outputStream2);
            an7.c(inputStream);
            an7.c(socket);
            ((List) an7Var.c.c).remove(this);
            throw th;
        }
        an7.c(inputStream);
        an7.c(socket);
        ((List) an7Var.c.c).remove(this);
    }
}

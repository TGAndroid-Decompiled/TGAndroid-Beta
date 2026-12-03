package defpackage;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.logging.Level;
public final class jo7 implements Runnable {
    public final InputStream a;
    public final Socket b;
    public final qo7 c;

    public jo7(qo7 qo7Var, InputStream inputStream, Socket socket) {
        this.c = qo7Var;
        this.a = inputStream;
        this.b = socket;
    }

    @Override
    public final void run() {
        OutputStream outputStream;
        InputStream inputStream = this.a;
        qo7 qo7Var = this.c;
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
            mo7 mo7Var = new mo7(qo7Var, new gj2((byte) 2), this.a, outputStream, socket.getInetAddress());
            while (!socket.isClosed()) {
                mo7Var.c();
            }
            qo7.c(outputStream);
        } catch (Exception e2) {
            e = e2;
            outputStream2 = outputStream;
            if ((!(e instanceof SocketException) || !"NanoHttpd Shutdown".equals(e.getMessage())) && !(e instanceof SocketTimeoutException)) {
                qo7.d.log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", (Throwable) e);
            }
            qo7.c(outputStream2);
            qo7.c(inputStream);
            qo7.c(socket);
            ((List) qo7Var.c.c).remove(this);
        } catch (Throwable th2) {
            th = th2;
            outputStream2 = outputStream;
            qo7.c(outputStream2);
            qo7.c(inputStream);
            qo7.c(socket);
            ((List) qo7Var.c.c).remove(this);
            throw th;
        }
        qo7.c(inputStream);
        qo7.c(socket);
        ((List) qo7Var.c.c).remove(this);
    }
}

package defpackage;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.logging.Level;
public final class tq7 implements Runnable {
    public final InputStream a;
    public final Socket b;
    public final br7 c;

    public tq7(br7 br7Var, InputStream inputStream, Socket socket) {
        this.c = br7Var;
        this.a = inputStream;
        this.b = socket;
    }

    @Override
    public final void run() {
        OutputStream outputStream;
        InputStream inputStream = this.a;
        br7 br7Var = this.c;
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
            xq7 xq7Var = new xq7(br7Var, new wq7((byte) 0), this.a, outputStream, socket.getInetAddress());
            while (!socket.isClosed()) {
                xq7Var.c();
            }
            br7.c(outputStream);
        } catch (Exception e2) {
            e = e2;
            outputStream2 = outputStream;
            if ((!(e instanceof SocketException) || !"NanoHttpd Shutdown".equals(e.getMessage())) && !(e instanceof SocketTimeoutException)) {
                br7.d.log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", (Throwable) e);
            }
            br7.c(outputStream2);
            br7.c(inputStream);
            br7.c(socket);
            ((List) br7Var.c.c).remove(this);
        } catch (Throwable th2) {
            th = th2;
            outputStream2 = outputStream;
            br7.c(outputStream2);
            br7.c(inputStream);
            br7.c(socket);
            ((List) br7Var.c.c).remove(this);
            throw th;
        }
        br7.c(inputStream);
        br7.c(socket);
        ((List) br7Var.c.c).remove(this);
    }
}

package defpackage;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
public final class awa extends Thread {
    public final ewf a;
    public final SocketFactory b;
    public final InetSocketAddress c;
    public final short d;
    public final ne e;
    public final ne f;

    public awa(ewf ewfVar, SocketFactory socketFactory, InetSocketAddress inetSocketAddress, int i, ne neVar, ne neVar2) {
        this.a = ewfVar;
        this.b = socketFactory;
        this.c = inetSocketAddress;
        this.d = i;
        this.e = neVar;
        this.f = neVar2;
    }

    public final void a(Exception exc) {
        boolean z;
        synchronized (this.a) {
            if (((CountDownLatch) this.f.c).getCount() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return;
            }
            this.a.D(exc);
            ((CountDownLatch) this.f.c).countDown();
        }
    }

    public final void b(Socket socket) {
        boolean z;
        synchronized (this.a) {
            if (((CountDownLatch) this.f.c).getCount() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return;
            }
            this.a.F(this, socket);
            ((CountDownLatch) this.f.c).countDown();
        }
    }

    @Override
    public final void run() {
        boolean z;
        Socket socket = null;
        try {
            ne neVar = this.e;
            if (neVar != null) {
                ((CountDownLatch) neVar.c).await(neVar.b, TimeUnit.MILLISECONDS);
            }
            ewf ewfVar = this.a;
            synchronized (ewfVar) {
                if (((Socket) ewfVar.d) != null) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (!z) {
                socket = this.b.createSocket();
                int i = e0a.a;
                socket.connect(this.c, this.d);
                b(socket);
            }
        } catch (Exception e) {
            a(e);
            if (socket != null) {
                try {
                    socket.close();
                } catch (IOException unused) {
                }
            }
        }
    }
}

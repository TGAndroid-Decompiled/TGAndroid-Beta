package defpackage;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
public final class oxa extends Thread {
    public final o9d a;
    public final SocketFactory b;
    public final InetSocketAddress c;
    public final short d;
    public final qd e;
    public final qd f;

    public oxa(o9d o9dVar, SocketFactory socketFactory, InetSocketAddress inetSocketAddress, int i, qd qdVar, qd qdVar2) {
        this.a = o9dVar;
        this.b = socketFactory;
        this.c = inetSocketAddress;
        this.d = i;
        this.e = qdVar;
        this.f = qdVar2;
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
            this.a.s(exc);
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
            this.a.t(this, socket);
            ((CountDownLatch) this.f.c).countDown();
        }
    }

    @Override
    public final void run() {
        boolean z;
        Socket socket = null;
        try {
            qd qdVar = this.e;
            if (qdVar != null) {
                ((CountDownLatch) qdVar.c).await(qdVar.b, TimeUnit.MILLISECONDS);
            }
            o9d o9dVar = this.a;
            synchronized (o9dVar) {
                if (((Socket) o9dVar.c) != null) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (!z) {
                socket = this.b.createSocket();
                int i = w0a.a;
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

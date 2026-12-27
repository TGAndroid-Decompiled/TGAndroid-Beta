package defpackage;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
public final class c7b extends Thread {
    public final t5f a;
    public final SocketFactory b;
    public final InetSocketAddress c;
    public final short d;
    public final re e;
    public final re f;

    public c7b(t5f t5fVar, SocketFactory socketFactory, InetSocketAddress inetSocketAddress, int i, re reVar, re reVar2) {
        this.a = t5fVar;
        this.b = socketFactory;
        this.c = inetSocketAddress;
        this.d = i;
        this.e = reVar;
        this.f = reVar2;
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
            this.a.N(exc);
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
            this.a.O(this, socket);
            ((CountDownLatch) this.f.c).countDown();
        }
    }

    @Override
    public final void run() {
        boolean z;
        Socket socket = null;
        try {
            re reVar = this.e;
            if (reVar != null) {
                ((CountDownLatch) reVar.c).await(reVar.b, TimeUnit.MILLISECONDS);
            }
            t5f t5fVar = this.a;
            synchronized (t5fVar) {
                if (((Socket) t5fVar.d) != null) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (!z) {
                socket = this.b.createSocket();
                int i = t9a.a;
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

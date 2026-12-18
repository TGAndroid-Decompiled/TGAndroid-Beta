package defpackage;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
public final class n5b extends Thread {
    public final zpa a;
    public final SocketFactory b;
    public final InetSocketAddress c;
    public final short d;
    public final rd e;
    public final rd f;

    public n5b(zpa zpaVar, SocketFactory socketFactory, InetSocketAddress inetSocketAddress, int i, rd rdVar, rd rdVar2) {
        this.a = zpaVar;
        this.b = socketFactory;
        this.c = inetSocketAddress;
        this.d = i;
        this.e = rdVar;
        this.f = rdVar2;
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
            this.a.c0(exc);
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
            this.a.e0(this, socket);
            ((CountDownLatch) this.f.c).countDown();
        }
    }

    @Override
    public final void run() {
        boolean z;
        Socket socket = null;
        try {
            rd rdVar = this.e;
            if (rdVar != null) {
                ((CountDownLatch) rdVar.c).await(rdVar.b, TimeUnit.MILLISECONDS);
            }
            zpa zpaVar = this.a;
            synchronized (zpaVar) {
                if (((Socket) zpaVar.d) != null) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (!z) {
                socket = this.b.createSocket();
                int i = m8a.a;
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

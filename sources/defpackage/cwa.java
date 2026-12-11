package defpackage;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
public final class cwa extends Thread {
    public final k7d a;
    public final SocketFactory b;
    public final InetSocketAddress c;
    public final short d;
    public final pd e;
    public final pd f;

    public cwa(k7d k7dVar, SocketFactory socketFactory, InetSocketAddress inetSocketAddress, int i, pd pdVar, pd pdVar2) {
        this.a = k7dVar;
        this.b = socketFactory;
        this.c = inetSocketAddress;
        this.d = i;
        this.e = pdVar;
        this.f = pdVar2;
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
            this.a.q(exc);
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
            pd pdVar = this.e;
            if (pdVar != null) {
                ((CountDownLatch) pdVar.c).await(pdVar.b, TimeUnit.MILLISECONDS);
            }
            k7d k7dVar = this.a;
            synchronized (k7dVar) {
                if (((Socket) k7dVar.c) != null) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (!z) {
                socket = this.b.createSocket();
                int i = oz9.a;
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

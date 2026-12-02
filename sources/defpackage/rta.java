package defpackage;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
public final class rta extends Thread {
    public final hea a;
    public final SocketFactory b;
    public final InetSocketAddress c;
    public final short d;
    public final ld e;
    public final ld f;

    public rta(hea heaVar, SocketFactory socketFactory, InetSocketAddress inetSocketAddress, int i, ld ldVar, ld ldVar2) {
        this.a = heaVar;
        this.b = socketFactory;
        this.c = inetSocketAddress;
        this.d = i;
        this.e = ldVar;
        this.f = ldVar2;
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
            this.a.G(exc);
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
            this.a.I(this, socket);
            ((CountDownLatch) this.f.c).countDown();
        }
    }

    @Override
    public final void run() {
        boolean z;
        Socket socket = null;
        try {
            ld ldVar = this.e;
            if (ldVar != null) {
                ((CountDownLatch) ldVar.c).await(ldVar.b, TimeUnit.MILLISECONDS);
            }
            hea heaVar = this.a;
            synchronized (heaVar) {
                if (((Socket) heaVar.c) != null) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (!z) {
                socket = this.b.createSocket();
                int i = kx9.a;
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

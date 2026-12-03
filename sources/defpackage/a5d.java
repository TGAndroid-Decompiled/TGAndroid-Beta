package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class a5d implements Runnable {
    public final byte a;
    public final d5d b;
    public final c5d c;

    public a5d(d5d d5dVar, c5d c5dVar, byte b) {
        this.a = b;
        this.b = d5dVar;
        this.c = c5dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c5d c5dVar = this.c;
        d5d d5dVar = this.b;
        switch (b) {
            case 0:
                if (((c5d) d5dVar.c) == c5dVar) {
                    d5dVar.d = null;
                    d5dVar.q(c5dVar);
                    return;
                }
                return;
            case 1:
                if (((c5d) d5dVar.c) == c5dVar) {
                    a5d a5dVar = (a5d) d5dVar.d;
                    if (a5dVar != null) {
                        pl.r(a5dVar);
                        d5dVar.d = null;
                    }
                    int i = c5dVar.d;
                    if (i == 0) {
                        d5dVar.q(c5dVar);
                        return;
                    }
                    a5d a5dVar2 = new a5d(d5dVar, c5dVar, (byte) 2);
                    d5dVar.e = a5dVar2;
                    pl.f3(a5dVar2, 20000L);
                    ev2 ev2Var = c5dVar.a;
                    ((ConnectionsManager) ev2Var.b).checkWebProxyInternal(c5dVar.b, i, new b5d(d5dVar, c5dVar));
                    return;
                }
                return;
            default:
                if (((c5d) d5dVar.c) == c5dVar) {
                    d5dVar.e = null;
                    d5dVar.q(c5dVar);
                    return;
                }
                return;
        }
    }
}

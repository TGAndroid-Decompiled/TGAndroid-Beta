package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class p6d implements Runnable {
    public final byte a;
    public final s6d b;
    public final r6d c;

    public p6d(s6d s6dVar, r6d r6dVar, byte b) {
        this.a = b;
        this.b = s6dVar;
        this.c = r6dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r6d r6dVar = this.c;
        s6d s6dVar = this.b;
        switch (b) {
            case 0:
                if (((r6d) s6dVar.c) == r6dVar) {
                    s6dVar.d = null;
                    s6dVar.p(r6dVar);
                    return;
                }
                return;
            case 1:
                if (((r6d) s6dVar.c) == r6dVar) {
                    p6d p6dVar = (p6d) s6dVar.d;
                    if (p6dVar != null) {
                        pl.r(p6dVar);
                        s6dVar.d = null;
                    }
                    int i = r6dVar.d;
                    if (i == 0) {
                        s6dVar.p(r6dVar);
                        return;
                    }
                    p6d p6dVar2 = new p6d(s6dVar, r6dVar, (byte) 2);
                    s6dVar.e = p6dVar2;
                    pl.f3(p6dVar2, 20000L);
                    dv2 dv2Var = r6dVar.a;
                    ((ConnectionsManager) dv2Var.b).checkWebProxyInternal(r6dVar.b, i, new q6d(s6dVar, r6dVar));
                    return;
                }
                return;
            default:
                if (((r6d) s6dVar.c) == r6dVar) {
                    s6dVar.e = null;
                    s6dVar.p(r6dVar);
                    return;
                }
                return;
        }
    }
}

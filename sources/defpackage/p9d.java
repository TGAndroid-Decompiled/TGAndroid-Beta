package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class p9d implements Runnable {
    public final byte a;
    public final s9d b;
    public final r9d c;

    public p9d(s9d s9dVar, r9d r9dVar, byte b) {
        this.a = b;
        this.b = s9dVar;
        this.c = r9dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r9d r9dVar = this.c;
        s9d s9dVar = this.b;
        switch (b) {
            case 0:
                if (((r9d) s9dVar.b) == r9dVar) {
                    s9dVar.c = null;
                    s9dVar.f(r9dVar);
                    return;
                }
                return;
            case 1:
                if (((r9d) s9dVar.b) == r9dVar) {
                    p9d p9dVar = (p9d) s9dVar.c;
                    if (p9dVar != null) {
                        bm.r(p9dVar);
                        s9dVar.c = null;
                    }
                    int i = r9dVar.d;
                    if (i == 0) {
                        s9dVar.f(r9dVar);
                        return;
                    }
                    p9d p9dVar2 = new p9d(s9dVar, r9dVar, (byte) 2);
                    s9dVar.d = p9dVar2;
                    bm.g3(p9dVar2, 20000L);
                    ff1 ff1Var = r9dVar.a;
                    ((ConnectionsManager) ff1Var.b).checkWebProxyInternal(r9dVar.b, i, new q9d(s9dVar, r9dVar));
                    return;
                }
                return;
            default:
                if (((r9d) s9dVar.b) == r9dVar) {
                    s9dVar.d = null;
                    s9dVar.f(r9dVar);
                    return;
                }
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class n9d implements Runnable {
    public final byte a;
    public final q9d b;
    public final p9d c;

    public n9d(q9d q9dVar, p9d p9dVar, byte b) {
        this.a = b;
        this.b = q9dVar;
        this.c = p9dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p9d p9dVar = this.c;
        q9d q9dVar = this.b;
        switch (b) {
            case 0:
                if (((p9d) q9dVar.b) == p9dVar) {
                    q9dVar.c = null;
                    q9dVar.f(p9dVar);
                    return;
                }
                return;
            case 1:
                if (((p9d) q9dVar.b) == p9dVar) {
                    n9d n9dVar = (n9d) q9dVar.c;
                    if (n9dVar != null) {
                        bm.r(n9dVar);
                        q9dVar.c = null;
                    }
                    int i = p9dVar.d;
                    if (i == 0) {
                        q9dVar.f(p9dVar);
                        return;
                    }
                    n9d n9dVar2 = new n9d(q9dVar, p9dVar, (byte) 2);
                    q9dVar.d = n9dVar2;
                    bm.g3(n9dVar2, 20000L);
                    ff1 ff1Var = p9dVar.a;
                    ((ConnectionsManager) ff1Var.b).checkWebProxyInternal(p9dVar.b, i, new o9d(q9dVar, p9dVar));
                    return;
                }
                return;
            default:
                if (((p9d) q9dVar.b) == p9dVar) {
                    q9dVar.d = null;
                    q9dVar.f(p9dVar);
                    return;
                }
                return;
        }
    }
}

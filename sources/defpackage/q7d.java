package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class q7d implements Runnable {
    public final byte a;
    public final t7d b;
    public final s7d c;

    public q7d(t7d t7dVar, s7d s7dVar, byte b) {
        this.a = b;
        this.b = t7dVar;
        this.c = s7dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s7d s7dVar = this.c;
        t7d t7dVar = this.b;
        switch (b) {
            case 0:
                if (((s7d) t7dVar.b) == s7dVar) {
                    t7dVar.c = null;
                    t7dVar.g(s7dVar);
                    return;
                }
                return;
            case 1:
                if (((s7d) t7dVar.b) == s7dVar) {
                    q7d q7dVar = (q7d) t7dVar.c;
                    if (q7dVar != null) {
                        bm.r(q7dVar);
                        t7dVar.c = null;
                    }
                    int i = s7dVar.d;
                    if (i == 0) {
                        t7dVar.g(s7dVar);
                        return;
                    }
                    q7d q7dVar2 = new q7d(t7dVar, s7dVar, (byte) 2);
                    t7dVar.d = q7dVar2;
                    bm.g3(q7dVar2, 20000L);
                    nv2 nv2Var = s7dVar.a;
                    ((ConnectionsManager) nv2Var.b).checkWebProxyInternal(s7dVar.b, i, new r7d(t7dVar, s7dVar));
                    return;
                }
                return;
            default:
                if (((s7d) t7dVar.b) == s7dVar) {
                    t7dVar.d = null;
                    t7dVar.g(s7dVar);
                    return;
                }
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class q1d implements Runnable {
    public final byte a;
    public final t1d b;
    public final s1d c;

    public q1d(t1d t1dVar, s1d s1dVar, byte b) {
        this.a = b;
        this.b = t1dVar;
        this.c = s1dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s1d s1dVar = this.c;
        t1d t1dVar = this.b;
        switch (b) {
            case 0:
                if (((s1d) t1dVar.c) == s1dVar) {
                    t1dVar.d = null;
                    t1dVar.s(s1dVar);
                    return;
                }
                return;
            case 1:
                if (((s1d) t1dVar.c) == s1dVar) {
                    q1d q1dVar = (q1d) t1dVar.d;
                    if (q1dVar != null) {
                        hm.r(q1dVar);
                        t1dVar.d = null;
                    }
                    int i = s1dVar.d;
                    if (i == 0) {
                        t1dVar.s(s1dVar);
                        return;
                    }
                    q1d q1dVar2 = new q1d(t1dVar, s1dVar, (byte) 2);
                    t1dVar.e = q1dVar2;
                    hm.d3(q1dVar2, 20000L);
                    uh2 uh2Var = s1dVar.a;
                    ((ConnectionsManager) uh2Var.b).checkWebProxyInternal(s1dVar.b, i, new r1d(t1dVar, s1dVar));
                    return;
                }
                return;
            default:
                if (((s1d) t1dVar.c) == s1dVar) {
                    t1dVar.e = null;
                    t1dVar.s(s1dVar);
                    return;
                }
                return;
        }
    }
}

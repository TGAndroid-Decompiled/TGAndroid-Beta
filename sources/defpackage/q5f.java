package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class q5f implements Runnable {
    public final byte a;
    public final t5f b;
    public final s5f c;

    public q5f(t5f t5fVar, s5f s5fVar, byte b) {
        this.a = b;
        this.b = t5fVar;
        this.c = s5fVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s5f s5fVar = this.c;
        t5f t5fVar = this.b;
        switch (b) {
            case 0:
                if (((s5f) t5fVar.c) == s5fVar) {
                    t5fVar.d = null;
                    t5fVar.l(s5fVar);
                    return;
                }
                return;
            case 1:
                if (((s5f) t5fVar.c) == s5fVar) {
                    q5f q5fVar = (q5f) t5fVar.d;
                    if (q5fVar != null) {
                        an.r(q5fVar);
                        t5fVar.d = null;
                    }
                    int i = s5fVar.d;
                    if (i == 0) {
                        t5fVar.l(s5fVar);
                        return;
                    }
                    q5f q5fVar2 = new q5f(t5fVar, s5fVar, (byte) 2);
                    t5fVar.e = q5fVar2;
                    an.i3(q5fVar2, 20000L);
                    oq2 oq2Var = s5fVar.a;
                    ((ConnectionsManager) oq2Var.b).checkWebProxyInternal(s5fVar.b, i, new r5f(t5fVar, s5fVar));
                    return;
                }
                return;
            default:
                if (((s5f) t5fVar.c) == s5fVar) {
                    t5fVar.e = null;
                    t5fVar.l(s5fVar);
                    return;
                }
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class o7g implements Runnable {
    public final byte a;
    public final r7g b;
    public final q7g c;

    public o7g(r7g r7gVar, q7g q7gVar, byte b) {
        this.a = b;
        this.b = r7gVar;
        this.c = q7gVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q7g q7gVar = this.c;
        r7g r7gVar = this.b;
        switch (b) {
            case 0:
                if (((q7g) r7gVar.b) == q7gVar) {
                    r7gVar.c = null;
                    r7gVar.q(q7gVar);
                    return;
                }
                return;
            case 1:
                if (((q7g) r7gVar.b) == q7gVar) {
                    o7g o7gVar = (o7g) r7gVar.c;
                    if (o7gVar != null) {
                        pm.r(o7gVar);
                        r7gVar.c = null;
                    }
                    int i = q7gVar.d;
                    if (i == 0) {
                        r7gVar.q(q7gVar);
                        return;
                    }
                    o7g o7gVar2 = new o7g(r7gVar, q7gVar, (byte) 2);
                    r7gVar.d = o7gVar2;
                    pm.i3(o7gVar2, 20000L);
                    mm2 mm2Var = q7gVar.a;
                    ((ConnectionsManager) mm2Var.b).checkWebProxyInternal(q7gVar.b, i, new p7g(r7gVar, q7gVar));
                    return;
                }
                return;
            default:
                if (((q7g) r7gVar.b) == q7gVar) {
                    r7gVar.d = null;
                    r7gVar.q(q7gVar);
                    return;
                }
                return;
        }
    }
}

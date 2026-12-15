package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class c9d implements Runnable {
    public final byte a;
    public final f9d b;
    public final e9d c;

    public c9d(f9d f9dVar, e9d e9dVar, byte b) {
        this.a = b;
        this.b = f9dVar;
        this.c = e9dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e9d e9dVar = this.c;
        f9d f9dVar = this.b;
        switch (b) {
            case 0:
                if (((e9d) f9dVar.b) == e9dVar) {
                    f9dVar.c = null;
                    f9dVar.f(e9dVar);
                    return;
                }
                return;
            case 1:
                if (((e9d) f9dVar.b) == e9dVar) {
                    c9d c9dVar = (c9d) f9dVar.c;
                    if (c9dVar != null) {
                        bm.r(c9dVar);
                        f9dVar.c = null;
                    }
                    int i = e9dVar.d;
                    if (i == 0) {
                        f9dVar.f(e9dVar);
                        return;
                    }
                    c9d c9dVar2 = new c9d(f9dVar, e9dVar, (byte) 2);
                    f9dVar.d = c9dVar2;
                    bm.g3(c9dVar2, 20000L);
                    ff1 ff1Var = e9dVar.a;
                    ((ConnectionsManager) ff1Var.b).checkWebProxyInternal(e9dVar.b, i, new d9d(f9dVar, e9dVar));
                    return;
                }
                return;
            default:
                if (((e9d) f9dVar.b) == e9dVar) {
                    f9dVar.d = null;
                    f9dVar.f(e9dVar);
                    return;
                }
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class a4d implements Runnable {
    public final byte a;
    public final d4d b;
    public final c4d c;

    public a4d(d4d d4dVar, c4d c4dVar, byte b) {
        this.a = b;
        this.b = d4dVar;
        this.c = c4dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c4d c4dVar = this.c;
        d4d d4dVar = this.b;
        switch (b) {
            case 0:
                if (((c4d) d4dVar.c) == c4dVar) {
                    d4dVar.d = null;
                    d4dVar.p(c4dVar);
                    return;
                }
                return;
            case 1:
                if (((c4d) d4dVar.c) == c4dVar) {
                    a4d a4dVar = (a4d) d4dVar.d;
                    if (a4dVar != null) {
                        gl.r(a4dVar);
                        d4dVar.d = null;
                    }
                    int i = c4dVar.d;
                    if (i == 0) {
                        d4dVar.p(c4dVar);
                        return;
                    }
                    a4d a4dVar2 = new a4d(d4dVar, c4dVar, (byte) 2);
                    d4dVar.e = a4dVar2;
                    gl.e3(a4dVar2, 20000L);
                    ku2 ku2Var = c4dVar.a;
                    ((ConnectionsManager) ku2Var.b).checkWebProxyInternal(c4dVar.b, i, new b4d(d4dVar, c4dVar));
                    return;
                }
                return;
            default:
                if (((c4d) d4dVar.c) == c4dVar) {
                    d4dVar.e = null;
                    d4dVar.p(c4dVar);
                    return;
                }
                return;
        }
    }
}

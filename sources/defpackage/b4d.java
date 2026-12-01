package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class b4d implements Runnable {
    public final byte a;
    public final e4d b;
    public final d4d c;

    public b4d(e4d e4dVar, d4d d4dVar, byte b) {
        this.a = b;
        this.b = e4dVar;
        this.c = d4dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d4d d4dVar = this.c;
        e4d e4dVar = this.b;
        switch (b) {
            case 0:
                if (((d4d) e4dVar.c) == d4dVar) {
                    e4dVar.d = null;
                    e4dVar.p(d4dVar);
                    return;
                }
                return;
            case 1:
                if (((d4d) e4dVar.c) == d4dVar) {
                    b4d b4dVar = (b4d) e4dVar.d;
                    if (b4dVar != null) {
                        gl.r(b4dVar);
                        e4dVar.d = null;
                    }
                    int i = d4dVar.d;
                    if (i == 0) {
                        e4dVar.p(d4dVar);
                        return;
                    }
                    b4d b4dVar2 = new b4d(e4dVar, d4dVar, (byte) 2);
                    e4dVar.e = b4dVar2;
                    gl.e3(b4dVar2, 20000L);
                    ku2 ku2Var = d4dVar.a;
                    ((ConnectionsManager) ku2Var.b).checkWebProxyInternal(d4dVar.b, i, new c4d(e4dVar, d4dVar));
                    return;
                }
                return;
            default:
                if (((d4d) e4dVar.c) == d4dVar) {
                    e4dVar.e = null;
                    e4dVar.p(d4dVar);
                    return;
                }
                return;
        }
    }
}

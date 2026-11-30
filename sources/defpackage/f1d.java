package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class f1d implements Runnable {
    public final byte a;
    public final i1d b;
    public final h1d c;

    public f1d(i1d i1dVar, h1d h1dVar, byte b) {
        this.a = b;
        this.b = i1dVar;
        this.c = h1dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h1d h1dVar = this.c;
        i1d i1dVar = this.b;
        switch (b) {
            case 0:
                if (((h1d) i1dVar.c) == h1dVar) {
                    i1dVar.d = null;
                    i1dVar.s(h1dVar);
                    return;
                }
                return;
            case 1:
                if (((h1d) i1dVar.c) == h1dVar) {
                    f1d f1dVar = (f1d) i1dVar.d;
                    if (f1dVar != null) {
                        gl.r(f1dVar);
                        i1dVar.d = null;
                    }
                    int i = h1dVar.d;
                    if (i == 0) {
                        i1dVar.s(h1dVar);
                        return;
                    }
                    f1d f1dVar2 = new f1d(i1dVar, h1dVar, (byte) 2);
                    i1dVar.e = f1dVar2;
                    gl.e3(f1dVar2, 20000L);
                    qt2 qt2Var = h1dVar.a;
                    ((ConnectionsManager) qt2Var.b).checkWebProxyInternal(h1dVar.b, i, new g1d(i1dVar, h1dVar));
                    return;
                }
                return;
            default:
                if (((h1d) i1dVar.c) == h1dVar) {
                    i1dVar.e = null;
                    i1dVar.s(h1dVar);
                    return;
                }
                return;
        }
    }
}

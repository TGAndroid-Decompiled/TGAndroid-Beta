package defpackage;

import org.telegram.tgnet.TLRPC;
public final class d3d implements phc {
    public final byte a;
    public final e3d b;

    public d3d(e3d e3dVar, byte b) {
        this.a = b;
        this.b = e3dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        e3d e3dVar = this.b;
        g3d g3dVar = (g3d) obj;
        switch (b) {
            case 0:
                e3dVar.l = null;
                e3dVar.i = true;
                TLRPC.TL_webPage tL_webPage = e3dVar.j;
                if (tL_webPage != null) {
                    g3d.o(tL_webPage);
                }
                e3dVar.j = g3dVar.c;
                e3dVar.c();
                return;
            default:
                e3dVar.l = null;
                e3dVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = e3dVar.j;
                if (tL_webPage2 != null) {
                    g3d.o(tL_webPage2);
                }
                e3dVar.j = g3dVar.c;
                e3dVar.c();
                return;
        }
    }
}

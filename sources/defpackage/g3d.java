package defpackage;

import org.telegram.tgnet.TLRPC;
public final class g3d implements shc {
    public final byte a;
    public final h3d b;

    public g3d(h3d h3dVar, byte b) {
        this.a = b;
        this.b = h3dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        h3d h3dVar = this.b;
        j3d j3dVar = (j3d) obj;
        switch (b) {
            case 0:
                h3dVar.l = null;
                h3dVar.i = true;
                TLRPC.TL_webPage tL_webPage = h3dVar.j;
                if (tL_webPage != null) {
                    j3d.o(tL_webPage);
                }
                h3dVar.j = j3dVar.c;
                h3dVar.c();
                return;
            default:
                h3dVar.l = null;
                h3dVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = h3dVar.j;
                if (tL_webPage2 != null) {
                    j3d.o(tL_webPage2);
                }
                h3dVar.j = j3dVar.c;
                h3dVar.c();
                return;
        }
    }
}

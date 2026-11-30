package defpackage;

import org.telegram.tgnet.TLRPC;
public final class d2d implements ngc {
    public final byte a;
    public final e2d b;

    public d2d(e2d e2dVar, byte b) {
        this.a = b;
        this.b = e2dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        e2d e2dVar = this.b;
        g2d g2dVar = (g2d) obj;
        switch (b) {
            case 0:
                e2dVar.l = null;
                e2dVar.i = true;
                TLRPC.TL_webPage tL_webPage = e2dVar.j;
                if (tL_webPage != null) {
                    g2d.o(tL_webPage);
                }
                e2dVar.j = g2dVar.c;
                e2dVar.c();
                return;
            default:
                e2dVar.l = null;
                e2dVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = e2dVar.j;
                if (tL_webPage2 != null) {
                    g2d.o(tL_webPage2);
                }
                e2dVar.j = g2dVar.c;
                e2dVar.c();
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
public final class h8d implements qmc {
    public final byte a;
    public final j8d b;

    public h8d(j8d j8dVar, byte b) {
        this.a = b;
        this.b = j8dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        j8d j8dVar = this.b;
        l8d l8dVar = (l8d) obj;
        switch (b) {
            case 0:
                j8dVar.l = null;
                j8dVar.i = true;
                TLRPC.TL_webPage tL_webPage = j8dVar.j;
                if (tL_webPage != null) {
                    l8d.o(tL_webPage);
                }
                j8dVar.j = l8dVar.c;
                j8dVar.c();
                return;
            default:
                j8dVar.l = null;
                j8dVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = j8dVar.j;
                if (tL_webPage2 != null) {
                    l8d.o(tL_webPage2);
                }
                j8dVar.j = l8dVar.c;
                j8dVar.c();
                return;
        }
    }
}

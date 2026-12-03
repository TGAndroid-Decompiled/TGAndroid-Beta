package defpackage;

import org.telegram.tgnet.TLRPC;
public final class g4d implements qic {
    public final byte a;
    public final h4d b;

    public g4d(h4d h4dVar, byte b) {
        this.a = b;
        this.b = h4dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        h4d h4dVar = this.b;
        j4d j4dVar = (j4d) obj;
        switch (b) {
            case 0:
                h4dVar.l = null;
                h4dVar.i = true;
                TLRPC.TL_webPage tL_webPage = h4dVar.j;
                if (tL_webPage != null) {
                    j4d.o(tL_webPage);
                }
                h4dVar.j = j4dVar.c;
                h4dVar.c();
                return;
            default:
                h4dVar.l = null;
                h4dVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = h4dVar.j;
                if (tL_webPage2 != null) {
                    j4d.o(tL_webPage2);
                }
                h4dVar.j = j4dVar.c;
                h4dVar.c();
                return;
        }
    }
}

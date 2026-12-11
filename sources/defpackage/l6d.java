package defpackage;

import org.telegram.tgnet.TLRPC;
public final class l6d implements xkc {
    public final byte a;
    public final n6d b;

    public l6d(n6d n6dVar, byte b) {
        this.a = b;
        this.b = n6dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        n6d n6dVar = this.b;
        p6d p6dVar = (p6d) obj;
        switch (b) {
            case 0:
                n6dVar.l = null;
                n6dVar.i = true;
                TLRPC.TL_webPage tL_webPage = n6dVar.j;
                if (tL_webPage != null) {
                    p6d.o(tL_webPage);
                }
                n6dVar.j = p6dVar.c;
                n6dVar.c();
                return;
            default:
                n6dVar.l = null;
                n6dVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = n6dVar.j;
                if (tL_webPage2 != null) {
                    p6d.o(tL_webPage2);
                }
                n6dVar.j = p6dVar.c;
                n6dVar.c();
                return;
        }
    }
}

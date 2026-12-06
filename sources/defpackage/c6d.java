package defpackage;

import org.telegram.tgnet.TLRPC;
public final class c6d implements mkc {
    public final byte a;
    public final d6d b;

    public c6d(d6d d6dVar, byte b) {
        this.a = b;
        this.b = d6dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        d6d d6dVar = this.b;
        f6d f6dVar = (f6d) obj;
        switch (b) {
            case 0:
                d6dVar.l = null;
                d6dVar.i = true;
                TLRPC.TL_webPage tL_webPage = d6dVar.j;
                if (tL_webPage != null) {
                    f6d.o(tL_webPage);
                }
                d6dVar.j = f6dVar.c;
                d6dVar.c();
                return;
            default:
                d6dVar.l = null;
                d6dVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = d6dVar.j;
                if (tL_webPage2 != null) {
                    f6d.o(tL_webPage2);
                }
                d6dVar.j = f6dVar.c;
                d6dVar.c();
                return;
        }
    }
}

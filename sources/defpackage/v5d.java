package defpackage;

import org.telegram.tgnet.TLRPC;
public final class v5d implements fkc {
    public final byte a;
    public final w5d b;

    public v5d(w5d w5dVar, byte b) {
        this.a = b;
        this.b = w5dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        w5d w5dVar = this.b;
        y5d y5dVar = (y5d) obj;
        switch (b) {
            case 0:
                w5dVar.l = null;
                w5dVar.i = true;
                TLRPC.TL_webPage tL_webPage = w5dVar.j;
                if (tL_webPage != null) {
                    y5d.o(tL_webPage);
                }
                w5dVar.j = y5dVar.c;
                w5dVar.c();
                return;
            default:
                w5dVar.l = null;
                w5dVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = w5dVar.j;
                if (tL_webPage2 != null) {
                    y5d.o(tL_webPage2);
                }
                w5dVar.j = y5dVar.c;
                w5dVar.c();
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
public final class v6d implements glc {
    public final byte a;
    public final x6d b;

    public v6d(x6d x6dVar, byte b) {
        this.a = b;
        this.b = x6dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        x6d x6dVar = this.b;
        z6d z6dVar = (z6d) obj;
        switch (b) {
            case 0:
                x6dVar.l = null;
                x6dVar.i = true;
                TLRPC.TL_webPage tL_webPage = x6dVar.j;
                if (tL_webPage != null) {
                    z6d.o(tL_webPage);
                }
                x6dVar.j = z6dVar.c;
                x6dVar.c();
                return;
            default:
                x6dVar.l = null;
                x6dVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = x6dVar.j;
                if (tL_webPage2 != null) {
                    z6d.o(tL_webPage2);
                }
                x6dVar.j = z6dVar.c;
                x6dVar.c();
                return;
        }
    }
}

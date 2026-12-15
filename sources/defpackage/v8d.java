package defpackage;

import org.telegram.tgnet.TLRPC;
public final class v8d implements cnc {
    public final byte a;
    public final w8d b;

    public v8d(w8d w8dVar, byte b) {
        this.a = b;
        this.b = w8dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        w8d w8dVar = this.b;
        y8d y8dVar = (y8d) obj;
        switch (b) {
            case 0:
                w8dVar.l = null;
                w8dVar.i = true;
                TLRPC.TL_webPage tL_webPage = w8dVar.j;
                if (tL_webPage != null) {
                    y8d.o(tL_webPage);
                }
                w8dVar.j = y8dVar.c;
                w8dVar.c();
                return;
            default:
                w8dVar.l = null;
                w8dVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = w8dVar.j;
                if (tL_webPage2 != null) {
                    y8d.o(tL_webPage2);
                }
                w8dVar.j = y8dVar.c;
                w8dVar.c();
                return;
        }
    }
}

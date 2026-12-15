package defpackage;

import org.telegram.tgnet.TLRPC;
public final class t8d implements zmc {
    public final byte a;
    public final u8d b;

    public t8d(u8d u8dVar, byte b) {
        this.a = b;
        this.b = u8dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        u8d u8dVar = this.b;
        w8d w8dVar = (w8d) obj;
        switch (b) {
            case 0:
                u8dVar.l = null;
                u8dVar.i = true;
                TLRPC.TL_webPage tL_webPage = u8dVar.j;
                if (tL_webPage != null) {
                    w8d.o(tL_webPage);
                }
                u8dVar.j = w8dVar.c;
                u8dVar.c();
                return;
            default:
                u8dVar.l = null;
                u8dVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = u8dVar.j;
                if (tL_webPage2 != null) {
                    w8d.o(tL_webPage2);
                }
                u8dVar.j = w8dVar.c;
                u8dVar.c();
                return;
        }
    }
}

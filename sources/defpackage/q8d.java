package defpackage;

import org.telegram.tgnet.TLRPC;
public final class q8d implements xmc {
    public final byte a;
    public final s8d b;

    public q8d(s8d s8dVar, byte b) {
        this.a = b;
        this.b = s8dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        s8d s8dVar = this.b;
        u8d u8dVar = (u8d) obj;
        switch (b) {
            case 0:
                s8dVar.l = null;
                s8dVar.i = true;
                TLRPC.TL_webPage tL_webPage = s8dVar.j;
                if (tL_webPage != null) {
                    u8d.o(tL_webPage);
                }
                s8dVar.j = u8dVar.c;
                s8dVar.c();
                return;
            default:
                s8dVar.l = null;
                s8dVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = s8dVar.j;
                if (tL_webPage2 != null) {
                    u8d.o(tL_webPage2);
                }
                s8dVar.j = u8dVar.c;
                s8dVar.c();
                return;
        }
    }
}

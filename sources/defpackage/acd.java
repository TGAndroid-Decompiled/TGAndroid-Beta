package defpackage;

import org.telegram.tgnet.TLRPC;
public final class acd implements cqc {
    public final byte a;
    public final bcd b;

    public acd(bcd bcdVar, byte b) {
        this.a = b;
        this.b = bcdVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        bcd bcdVar = this.b;
        dcd dcdVar = (dcd) obj;
        switch (b) {
            case 0:
                bcdVar.l = null;
                bcdVar.i = true;
                TLRPC.TL_webPage tL_webPage = bcdVar.j;
                if (tL_webPage != null) {
                    dcd.o(tL_webPage);
                }
                bcdVar.j = dcdVar.c;
                bcdVar.c();
                return;
            default:
                bcdVar.l = null;
                bcdVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = bcdVar.j;
                if (tL_webPage2 != null) {
                    dcd.o(tL_webPage2);
                }
                bcdVar.j = dcdVar.c;
                bcdVar.c();
                return;
        }
    }
}

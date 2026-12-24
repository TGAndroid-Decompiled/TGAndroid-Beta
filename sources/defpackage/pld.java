package defpackage;

import org.telegram.tgnet.TLRPC;
public final class pld implements kyc {
    public final byte a;
    public final qld b;

    public pld(qld qldVar, byte b) {
        this.a = b;
        this.b = qldVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        qld qldVar = this.b;
        sld sldVar = (sld) obj;
        switch (b) {
            case 0:
                qldVar.l = null;
                qldVar.i = true;
                TLRPC.TL_webPage tL_webPage = qldVar.j;
                if (tL_webPage != null) {
                    sld.o(tL_webPage);
                }
                qldVar.j = sldVar.c;
                qldVar.c();
                return;
            default:
                qldVar.l = null;
                qldVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = qldVar.j;
                if (tL_webPage2 != null) {
                    sld.o(tL_webPage2);
                }
                qldVar.j = sldVar.c;
                qldVar.c();
                return;
        }
    }
}

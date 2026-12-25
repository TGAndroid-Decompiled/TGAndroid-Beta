package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gkd implements cxc {
    public final byte a;
    public final hkd b;

    public gkd(hkd hkdVar, byte b) {
        this.a = b;
        this.b = hkdVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        hkd hkdVar = this.b;
        jkd jkdVar = (jkd) obj;
        switch (b) {
            case 0:
                hkdVar.l = null;
                hkdVar.i = true;
                TLRPC.TL_webPage tL_webPage = hkdVar.j;
                if (tL_webPage != null) {
                    jkd.o(tL_webPage);
                }
                hkdVar.j = jkdVar.c;
                hkdVar.c();
                return;
            default:
                hkdVar.l = null;
                hkdVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = hkdVar.j;
                if (tL_webPage2 != null) {
                    jkd.o(tL_webPage2);
                }
                hkdVar.j = jkdVar.c;
                hkdVar.c();
                return;
        }
    }
}

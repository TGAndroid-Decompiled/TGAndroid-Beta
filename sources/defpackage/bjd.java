package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bjd implements yvc {
    public final byte a;
    public final djd b;

    public bjd(djd djdVar, byte b) {
        this.a = b;
        this.b = djdVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        djd djdVar = this.b;
        fjd fjdVar = (fjd) obj;
        switch (b) {
            case 0:
                djdVar.l = null;
                djdVar.i = true;
                TLRPC.TL_webPage tL_webPage = djdVar.j;
                if (tL_webPage != null) {
                    fjd.o(tL_webPage);
                }
                djdVar.j = fjdVar.c;
                djdVar.c();
                return;
            default:
                djdVar.l = null;
                djdVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = djdVar.j;
                if (tL_webPage2 != null) {
                    fjd.o(tL_webPage2);
                }
                djdVar.j = fjdVar.c;
                djdVar.c();
                return;
        }
    }
}

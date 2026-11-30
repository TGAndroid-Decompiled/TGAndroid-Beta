package defpackage;

import org.telegram.tgnet.TLRPC;
public final class l0d implements gfc {
    public final byte a;
    public final m0d b;

    public l0d(m0d m0dVar, byte b) {
        this.a = b;
        this.b = m0dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        m0d m0dVar = this.b;
        o0d o0dVar = (o0d) obj;
        switch (b) {
            case 0:
                m0dVar.l = null;
                m0dVar.i = true;
                TLRPC.TL_webPage tL_webPage = m0dVar.j;
                if (tL_webPage != null) {
                    o0d.o(tL_webPage);
                }
                m0dVar.j = o0dVar.c;
                m0dVar.c();
                return;
            default:
                m0dVar.l = null;
                m0dVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = m0dVar.j;
                if (tL_webPage2 != null) {
                    o0d.o(tL_webPage2);
                }
                m0dVar.j = o0dVar.c;
                m0dVar.c();
                return;
        }
    }
}

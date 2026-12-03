package defpackage;

import org.telegram.tgnet.TLRPC;
public final class f4d implements pic {
    public final byte a;
    public final g4d b;

    public f4d(g4d g4dVar, byte b) {
        this.a = b;
        this.b = g4dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        g4d g4dVar = this.b;
        i4d i4dVar = (i4d) obj;
        switch (b) {
            case 0:
                g4dVar.l = null;
                g4dVar.i = true;
                TLRPC.TL_webPage tL_webPage = g4dVar.j;
                if (tL_webPage != null) {
                    i4d.o(tL_webPage);
                }
                g4dVar.j = i4dVar.c;
                g4dVar.c();
                return;
            default:
                g4dVar.l = null;
                g4dVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = g4dVar.j;
                if (tL_webPage2 != null) {
                    i4d.o(tL_webPage2);
                }
                g4dVar.j = i4dVar.c;
                g4dVar.c();
                return;
        }
    }
}

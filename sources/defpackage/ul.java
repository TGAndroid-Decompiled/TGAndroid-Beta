package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ul implements bm {
    public final byte a;
    public final em b;

    public ul(em emVar, byte b) {
        this.a = b;
        this.b = emVar;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        em emVar = this.b;
        switch (b) {
            case 0:
                emVar.e = document;
                emVar.i(false);
                return;
            default:
                emVar.e = document;
                emVar.i(false);
                return;
        }
    }
}

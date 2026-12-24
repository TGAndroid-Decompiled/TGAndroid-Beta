package defpackage;

import org.telegram.tgnet.TLRPC;
public final class hn implements on {
    public final byte a;
    public final rn b;

    public hn(rn rnVar, byte b) {
        this.a = b;
        this.b = rnVar;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        rn rnVar = this.b;
        switch (b) {
            case 0:
                rnVar.e = document;
                rnVar.i(false);
                return;
            default:
                rnVar.e = document;
                rnVar.i(false);
                return;
        }
    }
}

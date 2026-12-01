package defpackage;

import org.telegram.tgnet.TLRPC;
public final class fha implements vhc {
    public final byte a;
    public final ku0 b;
    public final TLRPC.Document c;

    public fha(ku0 ku0Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = ku0Var;
        this.c = document;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.Document document = this.c;
        ku0 ku0Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                ku0Var.a(str, document);
                return;
            default:
                ku0Var.a(str, document);
                return;
        }
    }
}

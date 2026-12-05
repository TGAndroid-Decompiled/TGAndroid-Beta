package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bja implements fkc {
    public final byte a;
    public final xu0 b;
    public final TLRPC.Document c;

    public bja(xu0 xu0Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = xu0Var;
        this.c = document;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.Document document = this.c;
        xu0 xu0Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                xu0Var.a(str, document);
                return;
            default:
                xu0Var.a(str, document);
                return;
        }
    }
}

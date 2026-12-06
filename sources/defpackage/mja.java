package defpackage;

import org.telegram.tgnet.TLRPC;
public final class mja implements mkc {
    public final byte a;
    public final cv0 b;
    public final TLRPC.Document c;

    public mja(cv0 cv0Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = cv0Var;
        this.c = document;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.Document document = this.c;
        cv0 cv0Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                cv0Var.a(str, document);
                return;
            default:
                cv0Var.a(str, document);
                return;
        }
    }
}

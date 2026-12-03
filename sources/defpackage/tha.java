package defpackage;

import org.telegram.tgnet.TLRPC;
public final class tha implements pic {
    public final byte a;
    public final wu0 b;
    public final TLRPC.Document c;

    public tha(wu0 wu0Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = wu0Var;
        this.c = document;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.Document document = this.c;
        wu0 wu0Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                wu0Var.a(str, document);
                return;
            default:
                wu0Var.a(str, document);
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
public final class fua implements cxc {
    public final byte a;
    public final tw0 b;
    public final TLRPC.Document c;

    public fua(tw0 tw0Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = tw0Var;
        this.c = document;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.Document document = this.c;
        tw0 tw0Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                tw0Var.a(str, document);
                return;
            default:
                tw0Var.a(str, document);
                return;
        }
    }
}

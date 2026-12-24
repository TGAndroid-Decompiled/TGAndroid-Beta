package defpackage;

import org.telegram.tgnet.TLRPC;
public final class fva implements kyc {
    public final byte a;
    public final uw0 b;
    public final TLRPC.Document c;

    public fva(uw0 uw0Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = uw0Var;
        this.c = document;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.Document document = this.c;
        uw0 uw0Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                uw0Var.a(str, document);
                return;
            default:
                uw0Var.a(str, document);
                return;
        }
    }
}

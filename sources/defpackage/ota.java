package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ota implements yvc {
    public final byte a;
    public final vv0 b;
    public final TLRPC.Document c;

    public ota(vv0 vv0Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = vv0Var;
        this.c = document;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.Document document = this.c;
        vv0 vv0Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                vv0Var.a(str, document);
                return;
            default:
                vv0Var.a(str, document);
                return;
        }
    }
}

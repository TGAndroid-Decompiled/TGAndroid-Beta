package defpackage;

import org.telegram.tgnet.TLRPC;
public final class nka implements d8f {
    public final byte a;
    public final pv0 b;
    public final TLRPC.Document c;

    public nka(pv0 pv0Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = pv0Var;
        this.c = document;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.Document document = this.c;
        pv0 pv0Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                pv0Var.a(str, document);
                return;
            default:
                pv0Var.a(str, document);
                return;
        }
    }
}

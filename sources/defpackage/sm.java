package defpackage;

import org.telegram.tgnet.TLRPC;
public final class sm implements zm {
    public final byte a;
    public final cn b;

    public sm(cn cnVar, byte b) {
        this.a = b;
        this.b = cnVar;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        cn cnVar = this.b;
        switch (b) {
            case 0:
                cnVar.e = document;
                cnVar.i(false);
                return;
            default:
                cnVar.e = document;
                cnVar.i(false);
                return;
        }
    }
}

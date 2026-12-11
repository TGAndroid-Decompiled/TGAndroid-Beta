package defpackage;

import org.telegram.tgnet.TLRPC;
public final class af4 implements Runnable {
    public final byte a;
    public final gf4 b;
    public final TLRPC.Document c;
    public final boolean d;

    public af4(gf4 gf4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = gf4Var;
        this.c = document;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        gf4 gf4Var = this.b;
        switch (b) {
            case 0:
                gf4Var.f0(document, z);
                return;
            default:
                gf4Var.c0(document, z);
                return;
        }
    }
}

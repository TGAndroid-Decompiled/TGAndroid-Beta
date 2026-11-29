package defpackage;

import org.telegram.tgnet.TLRPC;
public final class uc4 implements Runnable {
    public final byte a;
    public final ad4 b;
    public final TLRPC.Document c;
    public final boolean d;

    public uc4(ad4 ad4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = ad4Var;
        this.c = document;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        ad4 ad4Var = this.b;
        switch (b) {
            case 0:
                ad4Var.d0(document, z);
                return;
            default:
                ad4Var.a0(document, z);
                return;
        }
    }
}

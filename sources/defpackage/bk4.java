package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bk4 implements Runnable {
    public final byte a;
    public final hk4 b;
    public final TLRPC.Document c;
    public final boolean d;

    public bk4(hk4 hk4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = hk4Var;
        this.c = document;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        hk4 hk4Var = this.b;
        switch (b) {
            case 0:
                hk4Var.g0(document, z);
                return;
            default:
                hk4Var.d0(document, z);
                return;
        }
    }
}

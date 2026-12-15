package defpackage;

import org.telegram.tgnet.TLRPC;
public final class rf4 implements Runnable {
    public final byte a;
    public final xf4 b;
    public final TLRPC.Document c;
    public final boolean d;

    public rf4(xf4 xf4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = xf4Var;
        this.c = document;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        xf4 xf4Var = this.b;
        switch (b) {
            case 0:
                xf4Var.f0(document, z);
                return;
            default:
                xf4Var.c0(document, z);
                return;
        }
    }
}

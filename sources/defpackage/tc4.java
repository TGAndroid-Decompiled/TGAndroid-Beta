package defpackage;

import org.telegram.tgnet.TLRPC;
public final class tc4 implements Runnable {
    public final byte a;
    public final zc4 b;
    public final TLRPC.Document c;
    public final boolean d;

    public tc4(zc4 zc4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = zc4Var;
        this.c = document;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        zc4 zc4Var = this.b;
        switch (b) {
            case 0:
                zc4Var.e0(document, z);
                return;
            default:
                zc4Var.b0(document, z);
                return;
        }
    }
}

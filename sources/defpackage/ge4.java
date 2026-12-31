package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ge4 implements Runnable {
    public final byte a;
    public final le4 b;
    public final TLRPC.Document c;
    public final boolean d;

    public ge4(le4 le4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = le4Var;
        this.c = document;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        le4 le4Var = this.b;
        switch (b) {
            case 0:
                le4Var.g0(document, z);
                return;
            default:
                le4Var.d0(document, z);
                return;
        }
    }
}

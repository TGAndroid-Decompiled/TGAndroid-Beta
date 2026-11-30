package defpackage;

import org.telegram.tgnet.TLRPC;
public final class nc4 implements Runnable {
    public final byte a;
    public final tc4 b;
    public final TLRPC.Document c;
    public final boolean d;

    public nc4(tc4 tc4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = tc4Var;
        this.c = document;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        tc4 tc4Var = this.b;
        switch (b) {
            case 0:
                tc4Var.e0(document, z);
                return;
            default:
                tc4Var.b0(document, z);
                return;
        }
    }
}

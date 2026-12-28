package defpackage;

import org.telegram.tgnet.TLRPC;
public final class jg4 implements Runnable {
    public final byte a;
    public final og4 b;
    public final TLRPC.Document c;
    public final boolean d;

    public jg4(og4 og4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = og4Var;
        this.c = document;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        og4 og4Var = this.b;
        switch (b) {
            case 0:
                og4Var.g0(document, z);
                return;
            default:
                og4Var.d0(document, z);
                return;
        }
    }
}

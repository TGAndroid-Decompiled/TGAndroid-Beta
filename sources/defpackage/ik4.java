package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ik4 implements Runnable {
    public final byte a;
    public final ok4 b;
    public final TLRPC.Document c;
    public final boolean d;

    public ik4(ok4 ok4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = ok4Var;
        this.c = document;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        ok4 ok4Var = this.b;
        switch (b) {
            case 0:
                ok4Var.g0(document, z);
                return;
            default:
                ok4Var.d0(document, z);
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gk4 implements Runnable {
    public final byte a;
    public final mk4 b;
    public final TLRPC.Document c;
    public final boolean d;

    public gk4(mk4 mk4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = mk4Var;
        this.c = document;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        mk4 mk4Var = this.b;
        switch (b) {
            case 0:
                mk4Var.g0(document, z);
                return;
            default:
                mk4Var.d0(document, z);
                return;
        }
    }
}

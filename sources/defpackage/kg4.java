package defpackage;

import org.telegram.tgnet.TLRPC;
public final class kg4 implements Runnable {
    public final byte a;
    public final pg4 b;
    public final TLRPC.Document c;
    public final boolean d;

    public kg4(pg4 pg4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = pg4Var;
        this.c = document;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        pg4 pg4Var = this.b;
        switch (b) {
            case 0:
                pg4Var.g0(document, z);
                return;
            default:
                pg4Var.d0(document, z);
                return;
        }
    }
}

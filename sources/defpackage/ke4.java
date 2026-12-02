package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ke4 implements Runnable {
    public final byte a;
    public final qe4 b;
    public final TLRPC.Document c;
    public final boolean d;

    public ke4(qe4 qe4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = qe4Var;
        this.c = document;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        qe4 qe4Var = this.b;
        switch (b) {
            case 0:
                qe4Var.f0(document, z);
                return;
            default:
                qe4Var.c0(document, z);
                return;
        }
    }
}

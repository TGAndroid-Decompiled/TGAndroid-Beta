package defpackage;

import org.telegram.tgnet.TLRPC;
public final class pd4 implements Runnable {
    public final byte a;
    public final vd4 b;
    public final TLRPC.Document c;
    public final boolean d;

    public pd4(vd4 vd4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = vd4Var;
        this.c = document;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        vd4 vd4Var = this.b;
        switch (b) {
            case 0:
                vd4Var.f0(document, z);
                return;
            default:
                vd4Var.c0(document, z);
                return;
        }
    }
}

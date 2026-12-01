package defpackage;

import org.telegram.tgnet.TLRPC;
public final class od4 implements Runnable {
    public final byte a;
    public final ud4 b;
    public final TLRPC.Document c;
    public final boolean d;

    public od4(ud4 ud4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = ud4Var;
        this.c = document;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        ud4 ud4Var = this.b;
        switch (b) {
            case 0:
                ud4Var.f0(document, z);
                return;
            default:
                ud4Var.c0(document, z);
                return;
        }
    }
}

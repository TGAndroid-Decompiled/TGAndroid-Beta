package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bf4 implements Runnable {
    public final byte a;
    public final hf4 b;
    public final TLRPC.Document c;
    public final boolean d;

    public bf4(hf4 hf4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = hf4Var;
        this.c = document;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        hf4 hf4Var = this.b;
        switch (b) {
            case 0:
                hf4Var.f0(document, z);
                return;
            default:
                hf4Var.c0(document, z);
                return;
        }
    }
}

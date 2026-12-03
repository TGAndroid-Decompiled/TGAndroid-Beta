package defpackage;

import org.telegram.tgnet.TLRPC;
public final class je4 implements Runnable {
    public final byte a;
    public final pe4 b;
    public final TLRPC.Document c;
    public final boolean d;

    public je4(pe4 pe4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = pe4Var;
        this.c = document;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        pe4 pe4Var = this.b;
        switch (b) {
            case 0:
                pe4Var.f0(document, z);
                return;
            default:
                pe4Var.c0(document, z);
                return;
        }
    }
}

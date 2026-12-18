package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ej4 implements Runnable {
    public final byte a;
    public final kj4 b;
    public final TLRPC.Document c;
    public final boolean d;

    public ej4(kj4 kj4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = kj4Var;
        this.c = document;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        kj4 kj4Var = this.b;
        switch (b) {
            case 0:
                kj4Var.f0(document, z);
                return;
            default:
                kj4Var.c0(document, z);
                return;
        }
    }
}

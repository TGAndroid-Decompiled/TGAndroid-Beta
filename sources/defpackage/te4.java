package defpackage;

import org.telegram.tgnet.TLRPC;
public final class te4 implements Runnable {
    public final byte a;
    public final ze4 b;
    public final TLRPC.Document c;
    public final boolean d;

    public te4(ze4 ze4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = ze4Var;
        this.c = document;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        ze4 ze4Var = this.b;
        switch (b) {
            case 0:
                ze4Var.f0(document, z);
                return;
            default:
                ze4Var.c0(document, z);
                return;
        }
    }
}

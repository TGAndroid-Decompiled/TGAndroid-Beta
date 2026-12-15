package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gh7 implements Runnable {
    public final byte a;
    public final zi7 b;
    public final TLRPC.TL_error c;

    public gh7(zi7 zi7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = zi7Var;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        zi7 zi7Var = this.b;
        switch (b) {
            case 0:
                zi7Var.b(tL_error);
                return;
            default:
                zi7Var.b(tL_error);
                return;
        }
    }
}

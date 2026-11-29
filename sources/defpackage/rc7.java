package defpackage;

import org.telegram.tgnet.TLRPC;
public final class rc7 implements Runnable {
    public final byte a;
    public final ke7 b;
    public final TLRPC.TL_error c;

    public rc7(ke7 ke7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = ke7Var;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        ke7 ke7Var = this.b;
        switch (b) {
            case 0:
                ke7Var.b(tL_error);
                return;
            default:
                ke7Var.b(tL_error);
                return;
        }
    }
}

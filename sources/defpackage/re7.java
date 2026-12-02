package defpackage;

import org.telegram.tgnet.TLRPC;
public final class re7 implements Runnable {
    public final byte a;
    public final lg7 b;
    public final TLRPC.TL_error c;

    public re7(lg7 lg7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = lg7Var;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        lg7 lg7Var = this.b;
        switch (b) {
            case 0:
                lg7Var.b(tL_error);
                return;
            default:
                lg7Var.b(tL_error);
                return;
        }
    }
}

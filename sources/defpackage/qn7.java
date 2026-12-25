package defpackage;

import org.telegram.tgnet.TLRPC;
public final class qn7 implements Runnable {
    public final byte a;
    public final op7 b;
    public final TLRPC.TL_error c;

    public qn7(op7 op7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = op7Var;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        op7 op7Var = this.b;
        switch (b) {
            case 0:
                op7Var.b(tL_error);
                return;
            default:
                op7Var.b(tL_error);
                return;
        }
    }
}

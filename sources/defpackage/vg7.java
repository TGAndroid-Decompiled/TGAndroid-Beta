package defpackage;

import org.telegram.tgnet.TLRPC;
public final class vg7 implements Runnable {
    public final byte a;
    public final ti7 b;
    public final TLRPC.TL_error c;

    public vg7(ti7 ti7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = ti7Var;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        ti7 ti7Var = this.b;
        switch (b) {
            case 0:
                ti7Var.b(tL_error);
                return;
            default:
                ti7Var.b(tL_error);
                return;
        }
    }
}

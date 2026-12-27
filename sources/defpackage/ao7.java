package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ao7 implements Runnable {
    public final byte a;
    public final wp7 b;
    public final TLRPC.TL_error c;

    public ao7(wp7 wp7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = wp7Var;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        wp7 wp7Var = this.b;
        switch (b) {
            case 0:
                wp7Var.b(tL_error);
                return;
            default:
                wp7Var.b(tL_error);
                return;
        }
    }
}

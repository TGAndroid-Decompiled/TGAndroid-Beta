package defpackage;

import org.telegram.tgnet.TLRPC;
public final class df7 implements Runnable {
    public final byte a;
    public final wg7 b;
    public final TLRPC.TL_error c;

    public df7(wg7 wg7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = wg7Var;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        wg7 wg7Var = this.b;
        switch (b) {
            case 0:
                wg7Var.b(tL_error);
                return;
            default:
                wg7Var.b(tL_error);
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
public final class dg7 implements Runnable {
    public final byte a;
    public final wh7 b;
    public final TLRPC.TL_error c;

    public dg7(wh7 wh7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = wh7Var;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        wh7 wh7Var = this.b;
        switch (b) {
            case 0:
                wh7Var.b(tL_error);
                return;
            default:
                wh7Var.b(tL_error);
                return;
        }
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
public final class kf7 implements Runnable {
    public final byte a;
    public final ch7 b;
    public final TLRPC.TL_error c;

    public kf7(ch7 ch7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = ch7Var;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        ch7 ch7Var = this.b;
        switch (b) {
            case 0:
                ch7Var.b(tL_error);
                return;
            default:
                ch7Var.b(tL_error);
                return;
        }
    }
}

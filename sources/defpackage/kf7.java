package defpackage;

import org.telegram.tgnet.TLRPC;
public final class kf7 implements Runnable {
    public final byte a;
    public final gj7 b;
    public final TLRPC.TL_error c;
    public final long d;

    public kf7(gj7 gj7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                gj7Var.D(j, tL_error.text);
                yv7.f(gj7Var.currentAccount).k(343, Long.valueOf(j));
                return;
            default:
                gj7Var.D(j, tL_error.text);
                gj7Var.q1.remove(Long.valueOf(j));
                return;
        }
    }
}

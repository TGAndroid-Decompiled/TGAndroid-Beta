package defpackage;

import org.telegram.tgnet.TLRPC;
public final class jm7 implements Runnable {
    public final byte a;
    public final cq7 b;
    public final TLRPC.TL_error c;
    public final long d;

    public jm7(cq7 cq7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = cq7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        cq7 cq7Var = this.b;
        switch (b) {
            case 0:
                cq7Var.D(j, tL_error.text);
                v28.f(cq7Var.currentAccount).k(343, Long.valueOf(j));
                return;
            default:
                cq7Var.D(j, tL_error.text);
                cq7Var.q1.remove(Long.valueOf(j));
                return;
        }
    }
}

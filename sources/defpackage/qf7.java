package defpackage;

import org.telegram.tgnet.TLRPC;
public final class qf7 implements Runnable {
    public final byte a;
    public final lj7 b;
    public final TLRPC.TL_error c;
    public final long d;

    public qf7(lj7 lj7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = lj7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        lj7 lj7Var = this.b;
        switch (b) {
            case 0:
                lj7Var.D(j, tL_error.text);
                rv7.f(lj7Var.currentAccount).k(339, Long.valueOf(j));
                return;
            default:
                lj7Var.D(j, tL_error.text);
                lj7Var.n1.remove(Long.valueOf(j));
                return;
        }
    }
}

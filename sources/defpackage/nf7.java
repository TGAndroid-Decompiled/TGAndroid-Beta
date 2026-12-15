package defpackage;

import org.telegram.tgnet.TLRPC;
public final class nf7 implements Runnable {
    public final byte a;
    public final ij7 b;
    public final TLRPC.TL_error c;
    public final long d;

    public nf7(ij7 ij7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = ij7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        ij7 ij7Var = this.b;
        switch (b) {
            case 0:
                ij7Var.D(j, tL_error.text);
                ov7.f(ij7Var.currentAccount).k(339, Long.valueOf(j));
                return;
            default:
                ij7Var.D(j, tL_error.text);
                ij7Var.n1.remove(Long.valueOf(j));
                return;
        }
    }
}

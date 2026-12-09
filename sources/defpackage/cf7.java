package defpackage;

import org.telegram.tgnet.TLRPC;
public final class cf7 implements Runnable {
    public final byte a;
    public final xi7 b;
    public final TLRPC.TL_error c;
    public final long d;

    public cf7(xi7 xi7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = xi7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        xi7 xi7Var = this.b;
        switch (b) {
            case 0:
                xi7Var.D(j, tL_error.text);
                dv7.f(xi7Var.currentAccount).k(339, Long.valueOf(j));
                return;
            default:
                xi7Var.D(j, tL_error.text);
                xi7Var.n1.remove(Long.valueOf(j));
                return;
        }
    }
}

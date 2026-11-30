package defpackage;

import org.telegram.tgnet.TLRPC;
public final class db7 implements Runnable {
    public final byte a;
    public final ef7 b;
    public final TLRPC.TL_error c;
    public final long d;

    public db7(ef7 ef7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = ef7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        ef7 ef7Var = this.b;
        switch (b) {
            case 0:
                ef7Var.D(j, tL_error.text);
                lq7.f(ef7Var.currentAccount).k(337, Long.valueOf(j));
                return;
            default:
                ef7Var.D(j, tL_error.text);
                ef7Var.l1.remove(Long.valueOf(j));
                return;
        }
    }
}

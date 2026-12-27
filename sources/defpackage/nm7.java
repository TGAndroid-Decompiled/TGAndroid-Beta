package defpackage;

import org.telegram.tgnet.TLRPC;
public final class nm7 implements Runnable {
    public final byte a;
    public final kq7 b;
    public final TLRPC.TL_error c;
    public final long d;

    public nm7(kq7 kq7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = kq7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        kq7 kq7Var = this.b;
        switch (b) {
            case 0:
                kq7Var.D(j, tL_error.text);
                e38.f(kq7Var.currentAccount).k(343, Long.valueOf(j));
                return;
            default:
                kq7Var.D(j, tL_error.text);
                kq7Var.q1.remove(Long.valueOf(j));
                return;
        }
    }
}

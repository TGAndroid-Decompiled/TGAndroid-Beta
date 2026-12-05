package defpackage;

import org.telegram.tgnet.TLRPC;
public final class sd7 implements Runnable {
    public final byte a;
    public final kh7 b;
    public final TLRPC.TL_error c;
    public final long d;

    public sd7(kh7 kh7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = kh7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        kh7 kh7Var = this.b;
        switch (b) {
            case 0:
                kh7Var.D(j, tL_error.text);
                rt7.f(kh7Var.currentAccount).k(339, Long.valueOf(j));
                return;
            default:
                kh7Var.D(j, tL_error.text);
                kh7Var.n1.remove(Long.valueOf(j));
                return;
        }
    }
}

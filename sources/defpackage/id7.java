package defpackage;

import org.telegram.tgnet.TLRPC;
public final class id7 implements Runnable {
    public final byte a;
    public final ah7 b;
    public final TLRPC.TL_error c;
    public final long d;

    public id7(ah7 ah7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = ah7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        ah7 ah7Var = this.b;
        switch (b) {
            case 0:
                ah7Var.D(j, tL_error.text);
                es7.f(ah7Var.currentAccount).k(337, Long.valueOf(j));
                return;
            default:
                ah7Var.D(j, tL_error.text);
                ah7Var.n1.remove(Long.valueOf(j));
                return;
        }
    }
}

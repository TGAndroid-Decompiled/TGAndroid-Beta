package defpackage;

import org.telegram.tgnet.TLRPC;
public final class rf7 implements Runnable {
    public final byte a;
    public final mj7 b;
    public final TLRPC.TL_error c;
    public final long d;

    public rf7(mj7 mj7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = mj7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        mj7 mj7Var = this.b;
        switch (b) {
            case 0:
                mj7Var.D(j, tL_error.text);
                sv7.f(mj7Var.currentAccount).k(339, Long.valueOf(j));
                return;
            default:
                mj7Var.D(j, tL_error.text);
                mj7Var.n1.remove(Long.valueOf(j));
                return;
        }
    }
}

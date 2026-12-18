package defpackage;

import org.telegram.tgnet.TLRPC;
public final class il7 implements Runnable {
    public final byte a;
    public final ep7 b;
    public final TLRPC.TL_error c;
    public final long d;

    public il7(ep7 ep7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = ep7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                ep7Var.D(j, tL_error.text);
                v18.f(ep7Var.currentAccount).k(339, Long.valueOf(j));
                return;
            default:
                ep7Var.D(j, tL_error.text);
                ep7Var.q1.remove(Long.valueOf(j));
                return;
        }
    }
}

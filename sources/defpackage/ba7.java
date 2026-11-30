package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ba7 implements Runnable {
    public final byte a;
    public final ce7 b;
    public final TLRPC.TL_error c;
    public final long d;

    public ba7(ce7 ce7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = ce7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        ce7 ce7Var = this.b;
        switch (b) {
            case 0:
                ce7Var.D(j, tL_error.text);
                ep7.f(ce7Var.currentAccount).k(337, Long.valueOf(j));
                return;
            default:
                ce7Var.D(j, tL_error.text);
                ce7Var.l1.remove(Long.valueOf(j));
                return;
        }
    }
}

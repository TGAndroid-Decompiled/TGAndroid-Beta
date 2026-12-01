package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ec7 implements Runnable {
    public final byte a;
    public final fg7 b;
    public final TLRPC.TL_error c;
    public final long d;

    public ec7(fg7 fg7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                fg7Var.D(j, tL_error.text);
                kr7.f(fg7Var.currentAccount).k(337, Long.valueOf(j));
                return;
            default:
                fg7Var.D(j, tL_error.text);
                fg7Var.l1.remove(Long.valueOf(j));
                return;
        }
    }
}

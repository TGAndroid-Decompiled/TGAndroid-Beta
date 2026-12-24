package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ci7 implements Runnable {
    public final byte a;
    public final bk7 b;
    public final TLRPC.TL_error c;

    public ci7(bk7 bk7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = bk7Var;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        bk7 bk7Var = this.b;
        switch (b) {
            case 0:
                bk7Var.b(tL_error);
                return;
            default:
                bk7Var.b(tL_error);
                return;
        }
    }
}

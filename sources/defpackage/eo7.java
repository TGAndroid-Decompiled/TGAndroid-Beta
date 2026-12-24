package defpackage;

import org.telegram.tgnet.TLRPC;
public final class eo7 implements Runnable {
    public final byte a;
    public final bq7 b;
    public final TLRPC.TL_error c;

    public eo7(bq7 bq7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = bq7Var;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        bq7 bq7Var = this.b;
        switch (b) {
            case 0:
                bq7Var.b(tL_error);
                return;
            default:
                bq7Var.b(tL_error);
                return;
        }
    }
}

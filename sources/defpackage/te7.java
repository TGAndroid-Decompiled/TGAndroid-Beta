package defpackage;

import org.telegram.tgnet.TLRPC;
public final class te7 implements Runnable {
    public final byte a;
    public final mg7 b;
    public final TLRPC.TL_error c;

    public te7(mg7 mg7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = mg7Var;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        mg7 mg7Var = this.b;
        switch (b) {
            case 0:
                mg7Var.b(tL_error);
                return;
            default:
                mg7Var.b(tL_error);
                return;
        }
    }
}

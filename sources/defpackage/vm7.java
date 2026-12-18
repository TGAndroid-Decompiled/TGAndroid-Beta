package defpackage;

import org.telegram.tgnet.TLRPC;
public final class vm7 implements Runnable {
    public final byte a;
    public final qo7 b;
    public final TLRPC.TL_error c;

    public vm7(qo7 qo7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = qo7Var;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        qo7 qo7Var = this.b;
        switch (b) {
            case 0:
                qo7Var.b(tL_error);
                return;
            default:
                qo7Var.b(tL_error);
                return;
        }
    }
}

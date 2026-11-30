package defpackage;

import org.telegram.tgnet.TLRPC;
public final class vb7 implements Runnable {
    public final byte a;
    public final od7 b;
    public final TLRPC.TL_error c;

    public vb7(od7 od7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = od7Var;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        od7 od7Var = this.b;
        switch (b) {
            case 0:
                od7Var.b(tL_error);
                return;
            default:
                od7Var.b(tL_error);
                return;
        }
    }
}

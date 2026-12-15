package defpackage;

import org.telegram.tgnet.TLRPC;
public final class dh7 implements Runnable {
    public final byte a;
    public final wi7 b;
    public final TLRPC.TL_error c;

    public dh7(wi7 wi7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = wi7Var;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        wi7 wi7Var = this.b;
        switch (b) {
            case 0:
                wi7Var.b(tL_error);
                return;
            default:
                wi7Var.b(tL_error);
                return;
        }
    }
}

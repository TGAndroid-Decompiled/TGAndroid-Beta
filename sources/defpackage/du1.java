package defpackage;

import org.telegram.tgnet.TLRPC;
public final class du1 implements Runnable {
    public final byte a;
    public final dc7 b;

    public du1(oha ohaVar, dc7 dc7Var) {
        this.a = (byte) 2;
        this.b = dc7Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        dc7 dc7Var = this.b;
        switch (b) {
            case 0:
                dc7Var.q = false;
                return;
            case 1:
                a1f.f(dc7Var);
                return;
            case 2:
                if (dc7Var != null && (message = dc7Var.k) != null) {
                    message.reqId = 0;
                    return;
                }
                return;
            case 3:
                r60 r60Var = (r60) yle.Y4.remove(dc7Var);
                if (r60Var != null) {
                    r60Var.i = null;
                    return;
                }
                return;
            default:
                ex7.f(dc7Var.K1).k(118, dc7Var);
                return;
        }
    }

    public du1(dc7 dc7Var, byte b) {
        this.a = b;
        this.b = dc7Var;
    }
}

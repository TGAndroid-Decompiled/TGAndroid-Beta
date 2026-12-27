package defpackage;

import org.telegram.tgnet.TLRPC;
public final class rv1 implements Runnable {
    public final byte a;
    public final vh7 b;

    public rv1(wpa wpaVar, vh7 vh7Var) {
        this.a = (byte) 2;
        this.b = vh7Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        vh7 vh7Var = this.b;
        switch (b) {
            case 0:
                vh7Var.q = false;
                return;
            case 1:
                v6e.f(vh7Var);
                return;
            case 2:
                if (vh7Var != null && (message = vh7Var.k) != null) {
                    message.reqId = 0;
                    return;
                }
                return;
            case 3:
                g70 g70Var = (g70) ord.Y4.remove(vh7Var);
                if (g70Var != null) {
                    g70Var.i = null;
                    return;
                }
                return;
            default:
                e38.f(vh7Var.K1).k(118, vh7Var);
                return;
        }
    }

    public rv1(vh7 vh7Var, byte b) {
        this.a = b;
        this.b = vh7Var;
    }
}

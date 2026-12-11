package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ju1 implements Runnable {
    public final byte a;
    public final ca7 b;

    public ju1(ifa ifaVar, ca7 ca7Var) {
        this.a = (byte) 2;
        this.b = ca7Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        ca7 ca7Var = this.b;
        switch (b) {
            case 0:
                ca7Var.q = false;
                return;
            case 1:
                abc.f(ca7Var);
                return;
            case 2:
                if (ca7Var != null && (message = ca7Var.k) != null) {
                    message.reqId = 0;
                    return;
                }
                return;
            case 3:
                w50 w50Var = (w50) jwb.e5.remove(ca7Var);
                if (w50Var != null) {
                    w50Var.i = null;
                    return;
                }
                return;
            default:
                ru7.f(ca7Var.K1).k(118, ca7Var);
                return;
        }
    }

    public ju1(ca7 ca7Var, byte b) {
        this.a = b;
        this.b = ca7Var;
    }
}

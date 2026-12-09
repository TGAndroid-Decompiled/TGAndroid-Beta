package defpackage;

import org.telegram.tgnet.TLRPC;
public final class mu1 implements Runnable {
    public final byte a;
    public final pa7 b;

    public mu1(qfa qfaVar, pa7 pa7Var) {
        this.a = (byte) 2;
        this.b = pa7Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        pa7 pa7Var = this.b;
        switch (b) {
            case 0:
                pa7Var.q = false;
                return;
            case 1:
                gbc.f(pa7Var);
                return;
            case 2:
                if (pa7Var != null && (message = pa7Var.k) != null) {
                    message.reqId = 0;
                    return;
                }
                return;
            case 3:
                w50 w50Var = (w50) nwb.e5.remove(pa7Var);
                if (w50Var != null) {
                    w50Var.i = null;
                    return;
                }
                return;
            default:
                dv7.f(pa7Var.K1).k(118, pa7Var);
                return;
        }
    }

    public mu1(pa7 pa7Var, byte b) {
        this.a = b;
        this.b = pa7Var;
    }
}

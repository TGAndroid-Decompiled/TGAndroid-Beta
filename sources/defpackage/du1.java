package defpackage;

import org.telegram.tgnet.TLRPC;
public final class du1 implements Runnable {
    public final byte a;
    public final e97 b;

    public du1(kea keaVar, e97 e97Var) {
        this.a = (byte) 2;
        this.b = e97Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        e97 e97Var = this.b;
        switch (b) {
            case 0:
                e97Var.q = false;
                return;
            case 1:
                gac.f(e97Var);
                return;
            case 2:
                if (e97Var != null && (message = e97Var.k) != null) {
                    message.reqId = 0;
                    return;
                }
                return;
            case 3:
                m50 m50Var = (m50) lvb.e5.remove(e97Var);
                if (m50Var != null) {
                    m50Var.i = null;
                    return;
                }
                return;
            default:
                rt7.f(e97Var.K1).k(118, e97Var);
                return;
        }
    }

    public du1(e97 e97Var, byte b) {
        this.a = b;
        this.b = e97Var;
    }
}

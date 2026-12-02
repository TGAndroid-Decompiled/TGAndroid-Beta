package defpackage;

import org.telegram.tgnet.TLRPC;
public final class du1 implements Runnable {
    public final byte a;
    public final t87 b;

    public du1(dda ddaVar, t87 t87Var) {
        this.a = (byte) 2;
        this.b = t87Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        t87 t87Var = this.b;
        switch (b) {
            case 0:
                t87Var.q = false;
                return;
            case 1:
                s8c.f(t87Var);
                return;
            case 2:
                if (t87Var != null && (message = t87Var.k) != null) {
                    message.reqId = 0;
                    return;
                }
                return;
            case 3:
                l50 l50Var = (l50) xtb.e5.remove(t87Var);
                if (l50Var != null) {
                    l50Var.i = null;
                    return;
                }
                return;
            default:
                es7.f(t87Var.K1).k(116, t87Var);
                return;
        }
    }

    public du1(t87 t87Var, byte b) {
        this.a = b;
        this.b = t87Var;
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
public final class du1 implements Runnable {
    public final byte a;
    public final s87 b;

    public du1(cda cdaVar, s87 s87Var) {
        this.a = (byte) 2;
        this.b = s87Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        s87 s87Var = this.b;
        switch (b) {
            case 0:
                s87Var.q = false;
                return;
            case 1:
                r8c.f(s87Var);
                return;
            case 2:
                if (s87Var != null && (message = s87Var.k) != null) {
                    message.reqId = 0;
                    return;
                }
                return;
            case 3:
                l50 l50Var = (l50) wtb.e5.remove(s87Var);
                if (l50Var != null) {
                    l50Var.i = null;
                    return;
                }
                return;
            default:
                ds7.f(s87Var.K1).k(116, s87Var);
                return;
        }
    }

    public du1(s87 s87Var, byte b) {
        this.a = b;
        this.b = s87Var;
    }
}

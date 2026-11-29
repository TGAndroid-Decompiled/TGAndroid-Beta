package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bu1 implements Runnable {
    public final byte a;
    public final s67 b;

    public bu1(jaa jaaVar, s67 s67Var) {
        this.a = (byte) 2;
        this.b = s67Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        s67 s67Var = this.b;
        switch (b) {
            case 0:
                s67Var.q = false;
                return;
            case 1:
                if (v5c.l(s67Var)) {
                    v5c.A(s67Var, false, null);
                    return;
                }
                return;
            case 2:
                if (s67Var != null && (message = s67Var.k) != null) {
                    message.reqId = 0;
                    return;
                }
                return;
            case 3:
                o50 o50Var = (o50) brb.e5.remove(s67Var);
                if (o50Var != null) {
                    o50Var.i = null;
                    return;
                }
                return;
            default:
                op7.f(s67Var.K1).k(116, s67Var);
                return;
        }
    }

    public bu1(s67 s67Var, byte b) {
        this.a = b;
        this.b = s67Var;
    }
}

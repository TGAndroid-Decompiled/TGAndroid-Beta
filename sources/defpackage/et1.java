package defpackage;

import org.telegram.tgnet.TLRPC;
public final class et1 implements Runnable {
    public final byte a;
    public final a77 b;

    public et1(kba kbaVar, a77 a77Var) {
        this.a = (byte) 2;
        this.b = a77Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        a77 a77Var = this.b;
        switch (b) {
            case 0:
                a77Var.q = false;
                return;
            case 1:
                s6c.f(a77Var);
                return;
            case 2:
                if (a77Var != null && (message = a77Var.k) != null) {
                    message.reqId = 0;
                    return;
                }
                return;
            case 3:
                o40 o40Var = (o40) xrb.e5.remove(a77Var);
                if (o40Var != null) {
                    o40Var.i = null;
                    return;
                }
                return;
            default:
                lq7.f(a77Var.K1).k(116, a77Var);
                return;
        }
    }

    public et1(a77 a77Var, byte b) {
        this.a = b;
        this.b = a77Var;
    }
}

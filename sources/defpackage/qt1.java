package defpackage;

import org.telegram.tgnet.TLRPC;
public final class qt1 implements Runnable {
    public final byte a;
    public final a87 b;

    public qt1(nca ncaVar, a87 a87Var) {
        this.a = (byte) 2;
        this.b = a87Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        a87 a87Var = this.b;
        switch (b) {
            case 0:
                a87Var.q = false;
                return;
            case 1:
                x7c.f(a87Var);
                return;
            case 2:
                if (a87Var != null && (message = a87Var.k) != null) {
                    message.reqId = 0;
                    return;
                }
                return;
            case 3:
                y40 y40Var = (y40) ctb.e5.remove(a87Var);
                if (y40Var != null) {
                    y40Var.i = null;
                    return;
                }
                return;
            default:
                nr7.f(a87Var.K1).k(116, a87Var);
                return;
        }
    }

    public qt1(a87 a87Var, byte b) {
        this.a = b;
        this.b = a87Var;
    }
}

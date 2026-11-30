package defpackage;

import org.telegram.tgnet.TLRPC;
public final class et1 implements Runnable {
    public final byte a;
    public final y57 b;

    public et1(eaa eaaVar, y57 y57Var) {
        this.a = (byte) 2;
        this.b = y57Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        y57 y57Var = this.b;
        switch (b) {
            case 0:
                y57Var.q = false;
                return;
            case 1:
                if (l5c.l(y57Var)) {
                    l5c.A(y57Var, false, null);
                    return;
                }
                return;
            case 2:
                if (y57Var != null && (message = y57Var.k) != null) {
                    message.reqId = 0;
                    return;
                }
                return;
            case 3:
                o40 o40Var = (o40) pqb.e5.remove(y57Var);
                if (o40Var != null) {
                    o40Var.i = null;
                    return;
                }
                return;
            default:
                ep7.f(y57Var.K1).k(116, y57Var);
                return;
        }
    }

    public et1(y57 y57Var, byte b) {
        this.a = b;
        this.b = y57Var;
    }
}

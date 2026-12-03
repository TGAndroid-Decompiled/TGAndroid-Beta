package defpackage;

import org.telegram.tgnet.TLRPC;
public final class eu1 implements Runnable {
    public final byte a;
    public final u87 b;

    public eu1(dda ddaVar, u87 u87Var) {
        this.a = (byte) 2;
        this.b = u87Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        u87 u87Var = this.b;
        switch (b) {
            case 0:
                u87Var.q = false;
                return;
            case 1:
                s8c.f(u87Var);
                return;
            case 2:
                if (u87Var != null && (message = u87Var.k) != null) {
                    message.reqId = 0;
                    return;
                }
                return;
            case 3:
                m50 m50Var = (m50) wtb.e5.remove(u87Var);
                if (m50Var != null) {
                    m50Var.i = null;
                    return;
                }
                return;
            default:
                es7.f(u87Var.K1).k(116, u87Var);
                return;
        }
    }

    public eu1(u87 u87Var, byte b) {
        this.a = b;
        this.b = u87Var;
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bu1 implements Runnable {
    public final byte a;
    public final fc7 b;

    public bu1(pia piaVar, fc7 fc7Var) {
        this.a = (byte) 2;
        this.b = fc7Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        fc7 fc7Var = this.b;
        switch (b) {
            case 0:
                fc7Var.q = false;
                return;
            case 1:
                tfc.f(fc7Var);
                return;
            case 2:
                if (fc7Var != null && (message = fc7Var.k) != null) {
                    message.reqId = 0;
                    return;
                }
                return;
            case 3:
                x50 x50Var = (x50) p0c.Y4.remove(fc7Var);
                if (x50Var != null) {
                    x50Var.i = null;
                    return;
                }
                return;
            default:
                xw7.f(fc7Var.K1).k(118, fc7Var);
                return;
        }
    }

    public bu1(fc7 fc7Var, byte b) {
        this.a = b;
        this.b = fc7Var;
    }
}

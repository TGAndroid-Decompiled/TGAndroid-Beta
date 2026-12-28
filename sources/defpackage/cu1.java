package defpackage;

import org.telegram.tgnet.TLRPC;
public final class cu1 implements Runnable {
    public final byte a;
    public final xa7 b;

    public cu1(vfa vfaVar, xa7 xa7Var) {
        this.a = (byte) 2;
        this.b = xa7Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        xa7 xa7Var = this.b;
        switch (b) {
            case 0:
                xa7Var.q = false;
                return;
            case 1:
                xxe.f(xa7Var);
                return;
            case 2:
                if (xa7Var != null && (message = xa7Var.k) != null) {
                    message.reqId = 0;
                    return;
                }
                return;
            case 3:
                r60 r60Var = (r60) aje.Y4.remove(xa7Var);
                if (r60Var != null) {
                    r60Var.i = null;
                    return;
                }
                return;
            default:
                yv7.f(xa7Var.K1).k(118, xa7Var);
                return;
        }
    }

    public cu1(xa7 xa7Var, byte b) {
        this.a = b;
        this.b = xa7Var;
    }
}

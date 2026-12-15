package defpackage;

import org.telegram.tgnet.TLRPC;
public final class iu1 implements Runnable {
    public final byte a;
    public final xa7 b;

    public iu1(nga ngaVar, xa7 xa7Var) {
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
                tcc.f(xa7Var);
                return;
            case 2:
                if (xa7Var != null && (message = xa7Var.k) != null) {
                    message.reqId = 0;
                    return;
                }
                return;
            case 3:
                x50 x50Var = (x50) vxb.Y4.remove(xa7Var);
                if (x50Var != null) {
                    x50Var.i = null;
                    return;
                }
                return;
            default:
                ov7.f(xa7Var.K1).k(118, xa7Var);
                return;
        }
    }

    public iu1(xa7 xa7Var, byte b) {
        this.a = b;
        this.b = xa7Var;
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
public final class iu1 implements Runnable {
    public final byte a;
    public final ab7 b;

    public iu1(qga qgaVar, ab7 ab7Var) {
        this.a = (byte) 2;
        this.b = ab7Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        ab7 ab7Var = this.b;
        switch (b) {
            case 0:
                ab7Var.q = false;
                return;
            case 1:
                adc.f(ab7Var);
                return;
            case 2:
                if (ab7Var != null && (message = ab7Var.k) != null) {
                    message.reqId = 0;
                    return;
                }
                return;
            case 3:
                x50 x50Var = (x50) cyb.Y4.remove(ab7Var);
                if (x50Var != null) {
                    x50Var.i = null;
                    return;
                }
                return;
            default:
                rv7.f(ab7Var.K1).k(118, ab7Var);
                return;
        }
    }

    public iu1(ab7 ab7Var, byte b) {
        this.a = b;
        this.b = ab7Var;
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
public final class iu1 implements Runnable {
    public final byte a;
    public final bb7 b;

    public iu1(rga rgaVar, bb7 bb7Var) {
        this.a = (byte) 2;
        this.b = bb7Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        bb7 bb7Var = this.b;
        switch (b) {
            case 0:
                bb7Var.q = false;
                return;
            case 1:
                cdc.f(bb7Var);
                return;
            case 2:
                if (bb7Var != null && (message = bb7Var.k) != null) {
                    message.reqId = 0;
                    return;
                }
                return;
            case 3:
                x50 x50Var = (x50) eyb.Y4.remove(bb7Var);
                if (x50Var != null) {
                    x50Var.i = null;
                    return;
                }
                return;
            default:
                sv7.f(bb7Var.K1).k(118, bb7Var);
                return;
        }
    }

    public iu1(bb7 bb7Var, byte b) {
        this.a = b;
        this.b = bb7Var;
    }
}

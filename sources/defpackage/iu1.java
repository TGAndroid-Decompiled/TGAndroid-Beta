package defpackage;

import org.telegram.tgnet.TLRPC;
public final class iu1 implements Runnable {
    public final byte a;
    public final k97 b;

    public iu1(vea veaVar, k97 k97Var) {
        this.a = (byte) 2;
        this.b = k97Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        k97 k97Var = this.b;
        switch (b) {
            case 0:
                k97Var.q = false;
                return;
            case 1:
                mac.f(k97Var);
                return;
            case 2:
                if (k97Var != null && (message = k97Var.k) != null) {
                    message.reqId = 0;
                    return;
                }
                return;
            case 3:
                r50 r50Var = (r50) svb.e5.remove(k97Var);
                if (r50Var != null) {
                    r50Var.i = null;
                    return;
                }
                return;
            default:
                yt7.f(k97Var.K1).k(118, k97Var);
                return;
        }
    }

    public iu1(k97 k97Var, byte b) {
        this.a = b;
        this.b = k97Var;
    }
}

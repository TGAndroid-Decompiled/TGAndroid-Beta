package defpackage;

import org.telegram.tgnet.TLRPC;
public final class iu1 implements Runnable {
    public final byte a;
    public final db7 b;

    public iu1(tga tgaVar, db7 db7Var) {
        this.a = (byte) 2;
        this.b = db7Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        db7 db7Var = this.b;
        switch (b) {
            case 0:
                db7Var.q = false;
                return;
            case 1:
                edc.f(db7Var);
                return;
            case 2:
                if (db7Var != null && (message = db7Var.k) != null) {
                    message.reqId = 0;
                    return;
                }
                return;
            case 3:
                x50 x50Var = (x50) gyb.Y4.remove(db7Var);
                if (x50Var != null) {
                    x50Var.i = null;
                    return;
                }
                return;
            default:
                uv7.f(db7Var.K1).k(118, db7Var);
                return;
        }
    }

    public iu1(db7 db7Var, byte b) {
        this.a = b;
        this.b = db7Var;
    }
}

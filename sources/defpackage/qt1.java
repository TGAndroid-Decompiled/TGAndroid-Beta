package defpackage;

import org.telegram.tgnet.TLRPC;
public final class qt1 implements Runnable {
    public final byte a;
    public final z77 b;

    public qt1(oca ocaVar, z77 z77Var) {
        this.a = (byte) 2;
        this.b = z77Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        z77 z77Var = this.b;
        switch (b) {
            case 0:
                z77Var.q = false;
                return;
            case 1:
                z7c.f(z77Var);
                return;
            case 2:
                if (z77Var != null && (message = z77Var.k) != null) {
                    message.reqId = 0;
                    return;
                }
                return;
            case 3:
                y40 y40Var = (y40) etb.e5.remove(z77Var);
                if (y40Var != null) {
                    y40Var.i = null;
                    return;
                }
                return;
            default:
                or7.f(z77Var.K1).k(116, z77Var);
                return;
        }
    }

    public qt1(z77 z77Var, byte b) {
        this.a = b;
        this.b = z77Var;
    }
}

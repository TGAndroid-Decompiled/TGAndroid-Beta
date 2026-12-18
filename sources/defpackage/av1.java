package defpackage;

import org.telegram.tgnet.TLRPC;
public final class av1 implements Runnable {
    public final byte a;
    public final ug7 b;

    public av1(noa noaVar, ug7 ug7Var) {
        this.a = (byte) 2;
        this.b = ug7Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        ug7 ug7Var = this.b;
        switch (b) {
            case 0:
                ug7Var.q = false;
                return;
            case 1:
                nlc.f(ug7Var);
                return;
            case 2:
                if (ug7Var != null && (message = ug7Var.k) != null) {
                    message.reqId = 0;
                    return;
                }
                return;
            case 3:
                i60 i60Var = (i60) j6c.Y4.remove(ug7Var);
                if (i60Var != null) {
                    i60Var.i = null;
                    return;
                }
                return;
            default:
                v18.f(ug7Var.K1).k(118, ug7Var);
                return;
        }
    }

    public av1(ug7 ug7Var, byte b) {
        this.a = b;
        this.b = ug7Var;
    }
}

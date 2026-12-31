package defpackage;

import org.telegram.tgnet.TLMethod;
public final class bq7 implements Runnable {
    public final byte a;
    public final rq7 b;
    public final nq7 c;

    public bq7(rq7 rq7Var, nq7 nq7Var, byte b) {
        this.a = b;
        this.b = rq7Var;
        this.c = nq7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nq7 nq7Var = this.c;
        rq7 rq7Var = this.b;
        switch (b) {
            case 0:
                rq7Var.z1(nq7Var);
                return;
            default:
                rq7Var.getClass();
                nq7Var.K = null;
                ?? tLMethod = new TLMethod();
                tLMethod.max_position = nq7Var.J;
                rq7Var.getConnectionsManager().sendRequest(tLMethod, new up7(rq7Var, (byte) 1));
                return;
        }
    }
}

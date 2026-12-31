package defpackage;
public final class lq5 implements Runnable {
    public final byte a;
    public final nq5 b;
    public final Boolean c;

    public lq5(nq5 nq5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = nq5Var;
        this.c = bool;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        nq5 nq5Var = this.b;
        switch (b) {
            case 0:
                nq5Var.h.u.remove(nq5Var.a.e);
                pm.h3(new lq5(nq5Var, bool, (byte) 1));
                return;
            default:
                boolean booleanValue = bool.booleanValue();
                gq5 gq5Var = nq5Var.a;
                if (booleanValue) {
                    ws7.f(gq5Var.o).k(145, gq5Var.e, gq5Var.p);
                    return;
                } else {
                    ws7.f(gq5Var.o).k(146, gq5Var.e, 2);
                    return;
                }
        }
    }
}

package defpackage;
public final class bq5 implements Runnable {
    public final byte a;
    public final dq5 b;
    public final Boolean c;

    public bq5(dq5 dq5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = dq5Var;
        this.c = bool;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        dq5 dq5Var = this.b;
        switch (b) {
            case 0:
                dq5Var.h.u.remove(dq5Var.a.e);
                gl.d3(new bq5(dq5Var, bool, (byte) 1));
                return;
            default:
                boolean booleanValue = bool.booleanValue();
                wp5 wp5Var = dq5Var.a;
                if (booleanValue) {
                    nr7.f(wp5Var.o).k(143, wp5Var.e, wp5Var.p);
                    return;
                } else {
                    nr7.f(wp5Var.o).k(144, wp5Var.e, 2);
                    return;
                }
        }
    }
}

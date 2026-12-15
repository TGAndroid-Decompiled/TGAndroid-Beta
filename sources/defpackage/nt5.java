package defpackage;
public final class nt5 implements Runnable {
    public final byte a;
    public final pt5 b;
    public final Boolean c;

    public nt5(pt5 pt5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = pt5Var;
        this.c = bool;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        pt5 pt5Var = this.b;
        switch (b) {
            case 0:
                pt5Var.h.u.remove(pt5Var.a.e);
                bm.f3(new nt5(pt5Var, bool, (byte) 1));
                return;
            default:
                boolean booleanValue = bool.booleanValue();
                it5 it5Var = pt5Var.a;
                if (booleanValue) {
                    uv7.f(it5Var.o).k(145, it5Var.e, it5Var.p);
                    return;
                } else {
                    uv7.f(it5Var.o).k(146, it5Var.e, 2);
                    return;
                }
        }
    }
}

package defpackage;
public final class fz5 implements Runnable {
    public final byte a;
    public final iz5 b;

    public fz5(iz5 iz5Var, byte b) {
        this.a = b;
        this.b = iz5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iz5 iz5Var = this.b;
        switch (b) {
            case 0:
                nz5 nz5Var = iz5Var.h;
                ThreadLocal threadLocal = nz5.I;
                nz5Var.R(true);
                return;
            case 1:
                iz5Var.h.u.remove(iz5Var.a.e);
                an.h3(new fz5(iz5Var, (byte) 3));
                return;
            case 2:
                nz5 nz5Var2 = iz5Var.h;
                ThreadLocal threadLocal2 = nz5.I;
                nz5Var2.R(true);
                return;
            default:
                bz5 bz5Var = iz5Var.a;
                e38.f(bz5Var.o).k(146, bz5Var.e, 1);
                return;
        }
    }
}

package defpackage;
public final class mt5 implements Runnable {
    public final byte a;
    public final pt5 b;

    public mt5(pt5 pt5Var, byte b) {
        this.a = b;
        this.b = pt5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pt5 pt5Var = this.b;
        switch (b) {
            case 0:
                ut5 ut5Var = pt5Var.h;
                ThreadLocal threadLocal = ut5.I;
                ut5Var.R(true);
                return;
            case 1:
                pt5Var.h.u.remove(pt5Var.a.e);
                bm.f3(new mt5(pt5Var, (byte) 3));
                return;
            case 2:
                ut5 ut5Var2 = pt5Var.h;
                ThreadLocal threadLocal2 = ut5.I;
                ut5Var2.R(true);
                return;
            default:
                it5 it5Var = pt5Var.a;
                uv7.f(it5Var.o).k(146, it5Var.e, 1);
                return;
        }
    }
}

package defpackage;
public final class rt5 implements Runnable {
    public final byte a;
    public final ut5 b;

    public rt5(ut5 ut5Var, byte b) {
        this.a = b;
        this.b = ut5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ut5 ut5Var = this.b;
        switch (b) {
            case 0:
                zt5 zt5Var = ut5Var.h;
                ThreadLocal threadLocal = zt5.I;
                zt5Var.R(true);
                return;
            case 1:
                ut5Var.h.u.remove(ut5Var.a.e);
                nm.h3(new rt5(ut5Var, (byte) 3));
                return;
            case 2:
                zt5 zt5Var2 = ut5Var.h;
                ThreadLocal threadLocal2 = zt5.I;
                zt5Var2.R(true);
                return;
            default:
                nt5 nt5Var = ut5Var.a;
                ex7.f(nt5Var.o).k(146, nt5Var.e, 1);
                return;
        }
    }
}

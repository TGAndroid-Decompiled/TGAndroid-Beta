package defpackage;
public final class kt5 implements Runnable {
    public final byte a;
    public final nt5 b;

    public kt5(nt5 nt5Var, byte b) {
        this.a = b;
        this.b = nt5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nt5 nt5Var = this.b;
        switch (b) {
            case 0:
                st5 st5Var = nt5Var.h;
                ThreadLocal threadLocal = st5.I;
                st5Var.R(true);
                return;
            case 1:
                nt5Var.h.u.remove(nt5Var.a.e);
                bm.f3(new kt5(nt5Var, (byte) 3));
                return;
            case 2:
                st5 st5Var2 = nt5Var.h;
                ThreadLocal threadLocal2 = st5.I;
                st5Var2.R(true);
                return;
            default:
                gt5 gt5Var = nt5Var.a;
                sv7.f(gt5Var.o).k(146, gt5Var.e, 1);
                return;
        }
    }
}

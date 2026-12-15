package defpackage;
public final class ht5 implements Runnable {
    public final byte a;
    public final kt5 b;

    public ht5(kt5 kt5Var, byte b) {
        this.a = b;
        this.b = kt5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kt5 kt5Var = this.b;
        switch (b) {
            case 0:
                pt5 pt5Var = kt5Var.h;
                ThreadLocal threadLocal = pt5.I;
                pt5Var.R(true);
                return;
            case 1:
                kt5Var.h.u.remove(kt5Var.a.e);
                bm.f3(new ht5(kt5Var, (byte) 3));
                return;
            case 2:
                pt5 pt5Var2 = kt5Var.h;
                ThreadLocal threadLocal2 = pt5.I;
                pt5Var2.R(true);
                return;
            default:
                dt5 dt5Var = kt5Var.a;
                ov7.f(dt5Var.o).k(146, dt5Var.e, 1);
                return;
        }
    }
}

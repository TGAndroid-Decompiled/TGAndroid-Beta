package defpackage;
public final class jt5 implements Runnable {
    public final byte a;
    public final mt5 b;

    public jt5(mt5 mt5Var, byte b) {
        this.a = b;
        this.b = mt5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mt5 mt5Var = this.b;
        switch (b) {
            case 0:
                rt5 rt5Var = mt5Var.h;
                ThreadLocal threadLocal = rt5.I;
                rt5Var.R(true);
                return;
            case 1:
                mt5Var.h.u.remove(mt5Var.a.e);
                bm.f3(new jt5(mt5Var, (byte) 3));
                return;
            case 2:
                rt5 rt5Var2 = mt5Var.h;
                ThreadLocal threadLocal2 = rt5.I;
                rt5Var2.R(true);
                return;
            default:
                ft5 ft5Var = mt5Var.a;
                rv7.f(ft5Var.o).k(146, ft5Var.e, 1);
                return;
        }
    }
}

package defpackage;
public final class pt5 implements Runnable {
    public final byte a;
    public final st5 b;

    public pt5(st5 st5Var, byte b) {
        this.a = b;
        this.b = st5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        st5 st5Var = this.b;
        switch (b) {
            case 0:
                xt5 xt5Var = st5Var.h;
                ThreadLocal threadLocal = xt5.I;
                xt5Var.R(true);
                return;
            case 1:
                st5Var.h.u.remove(st5Var.a.e);
                nm.h3(new pt5(st5Var, (byte) 3));
                return;
            case 2:
                xt5 xt5Var2 = st5Var.h;
                ThreadLocal threadLocal2 = xt5.I;
                xt5Var2.R(true);
                return;
            default:
                lt5 lt5Var = st5Var.a;
                yv7.f(lt5Var.o).k(146, lt5Var.e, 1);
                return;
        }
    }
}

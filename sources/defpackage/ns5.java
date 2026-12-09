package defpackage;
public final class ns5 implements Runnable {
    public final byte a;
    public final qs5 b;

    public ns5(qs5 qs5Var, byte b) {
        this.a = b;
        this.b = qs5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qs5 qs5Var = this.b;
        switch (b) {
            case 0:
                vs5 vs5Var = qs5Var.h;
                ThreadLocal threadLocal = vs5.I;
                vs5Var.R(true);
                return;
            case 1:
                qs5Var.h.u.remove(qs5Var.a.e);
                bm.f3(new ns5(qs5Var, (byte) 3));
                return;
            case 2:
                vs5 vs5Var2 = qs5Var.h;
                ThreadLocal threadLocal2 = vs5.I;
                vs5Var2.R(true);
                return;
            default:
                js5 js5Var = qs5Var.a;
                dv7.f(js5Var.o).k(146, js5Var.e, 1);
                return;
        }
    }
}

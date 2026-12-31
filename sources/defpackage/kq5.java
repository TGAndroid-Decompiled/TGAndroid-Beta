package defpackage;
public final class kq5 implements Runnable {
    public final byte a;
    public final nq5 b;

    public kq5(nq5 nq5Var, byte b) {
        this.a = b;
        this.b = nq5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nq5 nq5Var = this.b;
        switch (b) {
            case 0:
                sq5 sq5Var = nq5Var.h;
                ThreadLocal threadLocal = sq5.I;
                sq5Var.R(true);
                return;
            case 1:
                nq5Var.h.u.remove(nq5Var.a.e);
                pm.h3(new kq5(nq5Var, (byte) 3));
                return;
            case 2:
                sq5 sq5Var2 = nq5Var.h;
                ThreadLocal threadLocal2 = sq5.I;
                sq5Var2.R(true);
                return;
            default:
                gq5 gq5Var = nq5Var.a;
                ws7.f(gq5Var.o).k(146, gq5Var.e, 1);
                return;
        }
    }
}

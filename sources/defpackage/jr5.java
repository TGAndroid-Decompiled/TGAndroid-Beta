package defpackage;
public final class jr5 implements Runnable {
    public final byte a;
    public final mr5 b;

    public jr5(mr5 mr5Var, byte b) {
        this.a = b;
        this.b = mr5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mr5 mr5Var = this.b;
        switch (b) {
            case 0:
                rr5 rr5Var = mr5Var.h;
                ThreadLocal threadLocal = rr5.I;
                rr5Var.R(true);
                return;
            case 1:
                mr5Var.h.u.remove(mr5Var.a.e);
                ul.e3(new jr5(mr5Var, (byte) 3));
                return;
            case 2:
                rr5 rr5Var2 = mr5Var.h;
                ThreadLocal threadLocal2 = rr5.I;
                rr5Var2.R(true);
                return;
            default:
                fr5 fr5Var = mr5Var.a;
                yt7.f(fr5Var.o).k(146, fr5Var.e, 1);
                return;
        }
    }
}

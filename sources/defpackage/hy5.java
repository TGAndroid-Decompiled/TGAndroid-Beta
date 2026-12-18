package defpackage;
public final class hy5 implements Runnable {
    public final byte a;
    public final ky5 b;

    public hy5(ky5 ky5Var, byte b) {
        this.a = b;
        this.b = ky5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ky5 ky5Var = this.b;
        switch (b) {
            case 0:
                py5 py5Var = ky5Var.h;
                ThreadLocal threadLocal = py5.I;
                py5Var.R(true);
                return;
            case 1:
                ky5Var.h.u.remove(ky5Var.a.e);
                cm.f3(new hy5(ky5Var, (byte) 3));
                return;
            case 2:
                py5 py5Var2 = ky5Var.h;
                ThreadLocal threadLocal2 = py5.I;
                py5Var2.R(true);
                return;
            default:
                dy5 dy5Var = ky5Var.a;
                v18.f(dy5Var.o).k(146, dy5Var.e, 1);
                return;
        }
    }
}

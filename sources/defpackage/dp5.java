package defpackage;
public final class dp5 implements Runnable {
    public final byte a;
    public final gp5 b;

    public dp5(gp5 gp5Var, byte b) {
        this.a = b;
        this.b = gp5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gp5 gp5Var = this.b;
        switch (b) {
            case 0:
                lp5 lp5Var = gp5Var.h;
                ThreadLocal threadLocal = lp5.I;
                lp5Var.Q(true);
                return;
            case 1:
                gp5Var.h.u.remove(gp5Var.a.e);
                hl.d3(new dp5(gp5Var, (byte) 3));
                return;
            case 2:
                lp5 lp5Var2 = gp5Var.h;
                ThreadLocal threadLocal2 = lp5.I;
                lp5Var2.Q(true);
                return;
            default:
                zo5 zo5Var = gp5Var.a;
                lq7.f(zo5Var.o).k(144, zo5Var.e, 1);
                return;
        }
    }
}

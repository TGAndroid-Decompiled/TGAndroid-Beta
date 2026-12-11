package defpackage;
public final class ms5 implements Runnable {
    public final byte a;
    public final ps5 b;

    public ms5(ps5 ps5Var, byte b) {
        this.a = b;
        this.b = ps5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ps5 ps5Var = this.b;
        switch (b) {
            case 0:
                us5 us5Var = ps5Var.h;
                ThreadLocal threadLocal = us5.I;
                us5Var.R(true);
                return;
            case 1:
                ps5Var.h.u.remove(ps5Var.a.e);
                am.f3(new ms5(ps5Var, (byte) 3));
                return;
            case 2:
                us5 us5Var2 = ps5Var.h;
                ThreadLocal threadLocal2 = us5.I;
                us5Var2.R(true);
                return;
            default:
                is5 is5Var = ps5Var.a;
                ru7.f(is5Var.o).k(146, is5Var.e, 1);
                return;
        }
    }
}

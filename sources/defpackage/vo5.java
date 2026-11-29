package defpackage;
public final class vo5 implements Runnable {
    public final byte a;
    public final yo5 b;

    public vo5(yo5 yo5Var, byte b) {
        this.a = b;
        this.b = yo5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yo5 yo5Var = this.b;
        switch (b) {
            case 0:
                dp5 dp5Var = yo5Var.h;
                ThreadLocal threadLocal = dp5.I;
                dp5Var.Q(true);
                return;
            case 1:
                yo5Var.h.u.remove(yo5Var.a.e);
                hm.c3(new vo5(yo5Var, (byte) 3));
                return;
            case 2:
                dp5 dp5Var2 = yo5Var.h;
                ThreadLocal threadLocal2 = dp5.I;
                dp5Var2.Q(true);
                return;
            default:
                ro5 ro5Var = yo5Var.a;
                op7.f(ro5Var.o).k(144, ro5Var.e, 1);
                return;
        }
    }
}

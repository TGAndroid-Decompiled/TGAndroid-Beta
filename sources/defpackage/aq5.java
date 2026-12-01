package defpackage;
public final class aq5 implements Runnable {
    public final byte a;
    public final dq5 b;

    public aq5(dq5 dq5Var, byte b) {
        this.a = b;
        this.b = dq5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dq5 dq5Var = this.b;
        switch (b) {
            case 0:
                iq5 iq5Var = dq5Var.h;
                ThreadLocal threadLocal = iq5.I;
                iq5Var.Q(true);
                return;
            case 1:
                dq5Var.h.u.remove(dq5Var.a.e);
                gl.d3(new aq5(dq5Var, (byte) 3));
                return;
            case 2:
                iq5 iq5Var2 = dq5Var.h;
                ThreadLocal threadLocal2 = iq5.I;
                iq5Var2.Q(true);
                return;
            default:
                wp5 wp5Var = dq5Var.a;
                nr7.f(wp5Var.o).k(144, wp5Var.e, 1);
                return;
        }
    }
}

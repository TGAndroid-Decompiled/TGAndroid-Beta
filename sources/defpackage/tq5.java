package defpackage;
public final class tq5 implements Runnable {
    public final byte a;
    public final wq5 b;

    public tq5(wq5 wq5Var, byte b) {
        this.a = b;
        this.b = wq5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wq5 wq5Var = this.b;
        switch (b) {
            case 0:
                br5 br5Var = wq5Var.h;
                ThreadLocal threadLocal = br5.I;
                br5Var.R(true);
                return;
            case 1:
                wq5Var.h.u.remove(wq5Var.a.e);
                ol.d3(new tq5(wq5Var, (byte) 3));
                return;
            case 2:
                br5 br5Var2 = wq5Var.h;
                ThreadLocal threadLocal2 = br5.I;
                br5Var2.R(true);
                return;
            default:
                pq5 pq5Var = wq5Var.a;
                ds7.f(pq5Var.o).k(144, pq5Var.e, 1);
                return;
        }
    }
}

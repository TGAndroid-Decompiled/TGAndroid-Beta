package defpackage;
public final class uq5 implements Runnable {
    public final byte a;
    public final xq5 b;

    public uq5(xq5 xq5Var, byte b) {
        this.a = b;
        this.b = xq5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xq5 xq5Var = this.b;
        switch (b) {
            case 0:
                cr5 cr5Var = xq5Var.h;
                ThreadLocal threadLocal = cr5.I;
                cr5Var.R(true);
                return;
            case 1:
                xq5Var.h.u.remove(xq5Var.a.e);
                ol.d3(new uq5(xq5Var, (byte) 3));
                return;
            case 2:
                cr5 cr5Var2 = xq5Var.h;
                ThreadLocal threadLocal2 = cr5.I;
                cr5Var2.R(true);
                return;
            default:
                qq5 qq5Var = xq5Var.a;
                es7.f(qq5Var.o).k(144, qq5Var.e, 1);
                return;
        }
    }
}

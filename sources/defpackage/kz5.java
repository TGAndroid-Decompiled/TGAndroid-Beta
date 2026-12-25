package defpackage;
public final class kz5 implements Runnable {
    public final byte a;
    public final nz5 b;

    public kz5(nz5 nz5Var, byte b) {
        this.a = b;
        this.b = nz5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nz5 nz5Var = this.b;
        switch (b) {
            case 0:
                sz5 sz5Var = nz5Var.h;
                ThreadLocal threadLocal = sz5.I;
                sz5Var.R(true);
                return;
            case 1:
                nz5Var.h.u.remove(nz5Var.a.e);
                cn.g3(new kz5(nz5Var, (byte) 3));
                return;
            case 2:
                sz5 sz5Var2 = nz5Var.h;
                ThreadLocal threadLocal2 = sz5.I;
                sz5Var2.R(true);
                return;
            default:
                gz5 gz5Var = nz5Var.a;
                v28.f(gz5Var.o).k(146, gz5Var.e, 1);
                return;
        }
    }
}

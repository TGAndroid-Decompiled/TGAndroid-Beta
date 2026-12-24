package defpackage;
public final class oz5 implements Runnable {
    public final byte a;
    public final rz5 b;

    public oz5(rz5 rz5Var, byte b) {
        this.a = b;
        this.b = rz5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rz5 rz5Var = this.b;
        switch (b) {
            case 0:
                wz5 wz5Var = rz5Var.h;
                ThreadLocal threadLocal = wz5.I;
                wz5Var.R(true);
                return;
            case 1:
                rz5Var.h.u.remove(rz5Var.a.e);
                cn.g3(new oz5(rz5Var, (byte) 3));
                return;
            case 2:
                wz5 wz5Var2 = rz5Var.h;
                ThreadLocal threadLocal2 = wz5.I;
                wz5Var2.R(true);
                return;
            default:
                kz5 kz5Var = rz5Var.a;
                j38.f(kz5Var.o).k(146, kz5Var.e, 1);
                return;
        }
    }
}

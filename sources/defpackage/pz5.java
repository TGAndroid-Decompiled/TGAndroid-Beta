package defpackage;
public final class pz5 implements Runnable {
    public final byte a;
    public final rz5 b;
    public final Boolean c;

    public pz5(rz5 rz5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = rz5Var;
        this.c = bool;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        rz5 rz5Var = this.b;
        switch (b) {
            case 0:
                rz5Var.h.u.remove(rz5Var.a.e);
                cn.g3(new pz5(rz5Var, bool, (byte) 1));
                return;
            default:
                boolean booleanValue = bool.booleanValue();
                kz5 kz5Var = rz5Var.a;
                if (booleanValue) {
                    j38.f(kz5Var.o).k(145, kz5Var.e, kz5Var.p);
                    return;
                } else {
                    j38.f(kz5Var.o).k(146, kz5Var.e, 2);
                    return;
                }
        }
    }
}

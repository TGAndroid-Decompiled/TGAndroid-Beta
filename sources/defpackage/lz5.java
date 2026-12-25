package defpackage;
public final class lz5 implements Runnable {
    public final byte a;
    public final nz5 b;
    public final Boolean c;

    public lz5(nz5 nz5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = nz5Var;
        this.c = bool;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        nz5 nz5Var = this.b;
        switch (b) {
            case 0:
                nz5Var.h.u.remove(nz5Var.a.e);
                cn.g3(new lz5(nz5Var, bool, (byte) 1));
                return;
            default:
                boolean booleanValue = bool.booleanValue();
                gz5 gz5Var = nz5Var.a;
                if (booleanValue) {
                    v28.f(gz5Var.o).k(145, gz5Var.e, gz5Var.p);
                    return;
                } else {
                    v28.f(gz5Var.o).k(146, gz5Var.e, 2);
                    return;
                }
        }
    }
}

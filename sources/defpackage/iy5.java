package defpackage;
public final class iy5 implements Runnable {
    public final byte a;
    public final ky5 b;
    public final Boolean c;

    public iy5(ky5 ky5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = ky5Var;
        this.c = bool;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        ky5 ky5Var = this.b;
        switch (b) {
            case 0:
                ky5Var.h.u.remove(ky5Var.a.e);
                cm.f3(new iy5(ky5Var, bool, (byte) 1));
                return;
            default:
                boolean booleanValue = bool.booleanValue();
                dy5 dy5Var = ky5Var.a;
                if (booleanValue) {
                    v18.f(dy5Var.o).k(145, dy5Var.e, dy5Var.p);
                    return;
                } else {
                    v18.f(dy5Var.o).k(146, dy5Var.e, 2);
                    return;
                }
        }
    }
}

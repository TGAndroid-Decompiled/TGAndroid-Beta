package defpackage;
public final class it5 implements Runnable {
    public final byte a;
    public final kt5 b;
    public final Boolean c;

    public it5(kt5 kt5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = kt5Var;
        this.c = bool;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        kt5 kt5Var = this.b;
        switch (b) {
            case 0:
                kt5Var.h.u.remove(kt5Var.a.e);
                bm.f3(new it5(kt5Var, bool, (byte) 1));
                return;
            default:
                boolean booleanValue = bool.booleanValue();
                dt5 dt5Var = kt5Var.a;
                if (booleanValue) {
                    ov7.f(dt5Var.o).k(145, dt5Var.e, dt5Var.p);
                    return;
                } else {
                    ov7.f(dt5Var.o).k(146, dt5Var.e, 2);
                    return;
                }
        }
    }
}

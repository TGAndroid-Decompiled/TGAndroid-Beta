package defpackage;
public final class lt5 implements Runnable {
    public final byte a;
    public final nt5 b;
    public final Boolean c;

    public lt5(nt5 nt5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = nt5Var;
        this.c = bool;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        nt5 nt5Var = this.b;
        switch (b) {
            case 0:
                nt5Var.h.u.remove(nt5Var.a.e);
                bm.f3(new lt5(nt5Var, bool, (byte) 1));
                return;
            default:
                boolean booleanValue = bool.booleanValue();
                gt5 gt5Var = nt5Var.a;
                if (booleanValue) {
                    sv7.f(gt5Var.o).k(145, gt5Var.e, gt5Var.p);
                    return;
                } else {
                    sv7.f(gt5Var.o).k(146, gt5Var.e, 2);
                    return;
                }
        }
    }
}

package defpackage;
public final class st5 implements Runnable {
    public final byte a;
    public final ut5 b;
    public final Boolean c;

    public st5(ut5 ut5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = ut5Var;
        this.c = bool;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        ut5 ut5Var = this.b;
        switch (b) {
            case 0:
                ut5Var.h.u.remove(ut5Var.a.e);
                nm.h3(new st5(ut5Var, bool, (byte) 1));
                return;
            default:
                boolean booleanValue = bool.booleanValue();
                nt5 nt5Var = ut5Var.a;
                if (booleanValue) {
                    ex7.f(nt5Var.o).k(145, nt5Var.e, nt5Var.p);
                    return;
                } else {
                    ex7.f(nt5Var.o).k(146, nt5Var.e, 2);
                    return;
                }
        }
    }
}

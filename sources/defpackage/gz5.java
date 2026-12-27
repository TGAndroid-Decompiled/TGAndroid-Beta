package defpackage;
public final class gz5 implements Runnable {
    public final byte a;
    public final iz5 b;
    public final Boolean c;

    public gz5(iz5 iz5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = iz5Var;
        this.c = bool;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        iz5 iz5Var = this.b;
        switch (b) {
            case 0:
                iz5Var.h.u.remove(iz5Var.a.e);
                an.h3(new gz5(iz5Var, bool, (byte) 1));
                return;
            default:
                boolean booleanValue = bool.booleanValue();
                bz5 bz5Var = iz5Var.a;
                if (booleanValue) {
                    e38.f(bz5Var.o).k(145, bz5Var.e, bz5Var.p);
                    return;
                } else {
                    e38.f(bz5Var.o).k(146, bz5Var.e, 2);
                    return;
                }
        }
    }
}

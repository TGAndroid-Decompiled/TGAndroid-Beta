package defpackage;
public final class ns5 implements Runnable {
    public final byte a;
    public final ps5 b;
    public final Boolean c;

    public ns5(ps5 ps5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = ps5Var;
        this.c = bool;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        ps5 ps5Var = this.b;
        switch (b) {
            case 0:
                ps5Var.h.u.remove(ps5Var.a.e);
                am.f3(new ns5(ps5Var, bool, (byte) 1));
                return;
            default:
                boolean booleanValue = bool.booleanValue();
                is5 is5Var = ps5Var.a;
                if (booleanValue) {
                    ru7.f(is5Var.o).k(145, is5Var.e, is5Var.p);
                    return;
                } else {
                    ru7.f(is5Var.o).k(146, is5Var.e, 2);
                    return;
                }
        }
    }
}

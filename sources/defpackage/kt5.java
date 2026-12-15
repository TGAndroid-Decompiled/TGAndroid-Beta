package defpackage;
public final class kt5 implements Runnable {
    public final byte a;
    public final mt5 b;
    public final Boolean c;

    public kt5(mt5 mt5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = mt5Var;
        this.c = bool;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        mt5 mt5Var = this.b;
        switch (b) {
            case 0:
                mt5Var.h.u.remove(mt5Var.a.e);
                bm.f3(new kt5(mt5Var, bool, (byte) 1));
                return;
            default:
                boolean booleanValue = bool.booleanValue();
                ft5 ft5Var = mt5Var.a;
                if (booleanValue) {
                    rv7.f(ft5Var.o).k(145, ft5Var.e, ft5Var.p);
                    return;
                } else {
                    rv7.f(ft5Var.o).k(146, ft5Var.e, 2);
                    return;
                }
        }
    }
}

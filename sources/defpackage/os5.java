package defpackage;
public final class os5 implements Runnable {
    public final byte a;
    public final qs5 b;
    public final Boolean c;

    public os5(qs5 qs5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = qs5Var;
        this.c = bool;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        qs5 qs5Var = this.b;
        switch (b) {
            case 0:
                qs5Var.h.u.remove(qs5Var.a.e);
                bm.f3(new os5(qs5Var, bool, (byte) 1));
                return;
            default:
                boolean booleanValue = bool.booleanValue();
                js5 js5Var = qs5Var.a;
                if (booleanValue) {
                    dv7.f(js5Var.o).k(145, js5Var.e, js5Var.p);
                    return;
                } else {
                    dv7.f(js5Var.o).k(146, js5Var.e, 2);
                    return;
                }
        }
    }
}

package defpackage;
public final class kr5 implements Runnable {
    public final byte a;
    public final mr5 b;
    public final Boolean c;

    public kr5(mr5 mr5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = mr5Var;
        this.c = bool;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        mr5 mr5Var = this.b;
        switch (b) {
            case 0:
                mr5Var.h.u.remove(mr5Var.a.e);
                ul.e3(new kr5(mr5Var, bool, (byte) 1));
                return;
            default:
                boolean booleanValue = bool.booleanValue();
                fr5 fr5Var = mr5Var.a;
                if (booleanValue) {
                    yt7.f(fr5Var.o).k(145, fr5Var.e, fr5Var.p);
                    return;
                } else {
                    yt7.f(fr5Var.o).k(146, fr5Var.e, 2);
                    return;
                }
        }
    }
}

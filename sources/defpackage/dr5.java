package defpackage;
public final class dr5 implements Runnable {
    public final byte a;
    public final fr5 b;
    public final Boolean c;

    public dr5(fr5 fr5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = fr5Var;
        this.c = bool;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        fr5 fr5Var = this.b;
        switch (b) {
            case 0:
                fr5Var.h.u.remove(fr5Var.a.e);
                pl.e3(new dr5(fr5Var, bool, (byte) 1));
                return;
            default:
                boolean booleanValue = bool.booleanValue();
                yq5 yq5Var = fr5Var.a;
                if (booleanValue) {
                    rt7.f(yq5Var.o).k(145, yq5Var.e, yq5Var.p);
                    return;
                } else {
                    rt7.f(yq5Var.o).k(146, yq5Var.e, 2);
                    return;
                }
        }
    }
}

package defpackage;
public final class cr5 implements Runnable {
    public final byte a;
    public final fr5 b;

    public cr5(fr5 fr5Var, byte b) {
        this.a = b;
        this.b = fr5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fr5 fr5Var = this.b;
        switch (b) {
            case 0:
                kr5 kr5Var = fr5Var.h;
                ThreadLocal threadLocal = kr5.I;
                kr5Var.R(true);
                return;
            case 1:
                fr5Var.h.u.remove(fr5Var.a.e);
                pl.e3(new cr5(fr5Var, (byte) 3));
                return;
            case 2:
                kr5 kr5Var2 = fr5Var.h;
                ThreadLocal threadLocal2 = kr5.I;
                kr5Var2.R(true);
                return;
            default:
                yq5 yq5Var = fr5Var.a;
                rt7.f(yq5Var.o).k(146, yq5Var.e, 1);
                return;
        }
    }
}

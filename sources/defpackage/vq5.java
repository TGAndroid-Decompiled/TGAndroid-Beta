package defpackage;
public final class vq5 implements Runnable {
    public final byte a;
    public final yq5 b;

    public vq5(yq5 yq5Var, byte b) {
        this.a = b;
        this.b = yq5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yq5 yq5Var = this.b;
        switch (b) {
            case 0:
                dr5 dr5Var = yq5Var.h;
                ThreadLocal threadLocal = dr5.I;
                dr5Var.R(true);
                return;
            case 1:
                yq5Var.h.u.remove(yq5Var.a.e);
                pl.e3(new vq5(yq5Var, (byte) 3));
                return;
            case 2:
                dr5 dr5Var2 = yq5Var.h;
                ThreadLocal threadLocal2 = dr5.I;
                dr5Var2.R(true);
                return;
            default:
                rq5 rq5Var = yq5Var.a;
                es7.f(rq5Var.o).k(144, rq5Var.e, 1);
                return;
        }
    }
}

package defpackage;
public final class ie2 implements Runnable {
    public final byte a;
    public final ne2 b;

    public ie2(ne2 ne2Var, byte b) {
        this.a = b;
        this.b = ne2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ne2 ne2Var = this.b;
        switch (b) {
            case 0:
                yv7.f(ne2Var.C.a).k(168, Long.valueOf(ne2Var.c), Long.valueOf(ne2Var.b.id), Boolean.FALSE);
                return;
            case 1:
                ne2Var.E = false;
                ne2Var.d();
                yv7.f(ne2Var.C.a).k(174, new Object[0]);
                return;
            case 2:
            default:
                ne2Var.e();
                return;
        }
    }
}

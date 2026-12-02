package defpackage;
public final class vd6 implements Runnable {
    public final byte a;
    public final xd6 b;

    public vd6(xd6 xd6Var, byte b) {
        this.a = b;
        this.b = xd6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xd6 xd6Var = this.b;
        switch (b) {
            case 0:
                xd6Var.u();
                es7.f(xd6Var.e).k(176, Long.valueOf(xd6Var.s.id));
                xd6Var.E(true);
                return;
            case 1:
                xd6Var.A();
                return;
            case 2:
                xd6Var.B();
                return;
            case 3:
                es7.f(xd6Var.e).k(176, Long.valueOf(xd6Var.j()));
                return;
            case 4:
            case 7:
                xd6Var.G();
                return;
            case 5:
                xd6Var.B();
                return;
            case 6:
                if (!xd6Var.w) {
                    xd6Var.x();
                    return;
                }
                return;
            case 8:
                xd6Var.A();
                return;
            default:
                xd6Var.f();
                return;
        }
    }
}

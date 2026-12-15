package defpackage;
public final class lg6 implements Runnable {
    public final byte a;
    public final ng6 b;

    public lg6(ng6 ng6Var, byte b) {
        this.a = b;
        this.b = ng6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ng6 ng6Var = this.b;
        switch (b) {
            case 0:
                ng6Var.u();
                ov7.f(ng6Var.e).k(178, Long.valueOf(ng6Var.s.id));
                ng6Var.E(true);
                return;
            case 1:
                ng6Var.A();
                return;
            case 2:
                ng6Var.B();
                return;
            case 3:
                ov7.f(ng6Var.e).k(178, Long.valueOf(ng6Var.j()));
                return;
            case 4:
            case 7:
                ng6Var.G();
                return;
            case 5:
                ng6Var.B();
                return;
            case 6:
                if (!ng6Var.w) {
                    ng6Var.x();
                    return;
                }
                return;
            case 8:
                ng6Var.A();
                return;
            default:
                ng6Var.f();
                return;
        }
    }
}

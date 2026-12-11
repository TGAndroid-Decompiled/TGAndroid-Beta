package defpackage;
public final class pf6 implements Runnable {
    public final byte a;
    public final rf6 b;

    public pf6(rf6 rf6Var, byte b) {
        this.a = b;
        this.b = rf6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rf6 rf6Var = this.b;
        switch (b) {
            case 0:
                rf6Var.u();
                ru7.f(rf6Var.e).k(178, Long.valueOf(rf6Var.s.id));
                rf6Var.E(true);
                return;
            case 1:
                rf6Var.A();
                return;
            case 2:
                rf6Var.B();
                return;
            case 3:
                ru7.f(rf6Var.e).k(178, Long.valueOf(rf6Var.j()));
                return;
            case 4:
            case 7:
                rf6Var.G();
                return;
            case 5:
                rf6Var.B();
                return;
            case 6:
                if (!rf6Var.w) {
                    rf6Var.x();
                    return;
                }
                return;
            case 8:
                rf6Var.A();
                return;
            default:
                rf6Var.f();
                return;
        }
    }
}

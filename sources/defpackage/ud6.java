package defpackage;
public final class ud6 implements Runnable {
    public final byte a;
    public final wd6 b;

    public ud6(wd6 wd6Var, byte b) {
        this.a = b;
        this.b = wd6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wd6 wd6Var = this.b;
        switch (b) {
            case 0:
                wd6Var.u();
                ds7.f(wd6Var.e).k(176, Long.valueOf(wd6Var.s.id));
                wd6Var.E(true);
                return;
            case 1:
                wd6Var.A();
                return;
            case 2:
                wd6Var.B();
                return;
            case 3:
                ds7.f(wd6Var.e).k(176, Long.valueOf(wd6Var.j()));
                return;
            case 4:
            case 7:
                wd6Var.G();
                return;
            case 5:
                wd6Var.B();
                return;
            case 6:
                if (!wd6Var.w) {
                    wd6Var.x();
                    return;
                }
                return;
            case 8:
                wd6Var.A();
                return;
            default:
                wd6Var.f();
                return;
        }
    }
}

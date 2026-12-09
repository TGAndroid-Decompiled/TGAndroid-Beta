package defpackage;
public final class qf6 implements Runnable {
    public final byte a;
    public final sf6 b;

    public qf6(sf6 sf6Var, byte b) {
        this.a = b;
        this.b = sf6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sf6 sf6Var = this.b;
        switch (b) {
            case 0:
                sf6Var.u();
                dv7.f(sf6Var.e).k(178, Long.valueOf(sf6Var.s.id));
                sf6Var.E(true);
                return;
            case 1:
                sf6Var.A();
                return;
            case 2:
                sf6Var.B();
                return;
            case 3:
                dv7.f(sf6Var.e).k(178, Long.valueOf(sf6Var.j()));
                return;
            case 4:
            case 7:
                sf6Var.G();
                return;
            case 5:
                sf6Var.B();
                return;
            case 6:
                if (!sf6Var.w) {
                    sf6Var.x();
                    return;
                }
                return;
            case 8:
                sf6Var.A();
                return;
            default:
                sf6Var.f();
                return;
        }
    }
}

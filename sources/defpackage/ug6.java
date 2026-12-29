package defpackage;
public final class ug6 implements Runnable {
    public final byte a;
    public final wg6 b;

    public ug6(wg6 wg6Var, byte b) {
        this.a = b;
        this.b = wg6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wg6 wg6Var = this.b;
        switch (b) {
            case 0:
                wg6Var.u();
                ex7.f(wg6Var.e).k(178, Long.valueOf(wg6Var.s.id));
                wg6Var.E(true);
                return;
            case 1:
                wg6Var.A();
                return;
            case 2:
                wg6Var.B();
                return;
            case 3:
                ex7.f(wg6Var.e).k(178, Long.valueOf(wg6Var.j()));
                return;
            case 4:
            case 7:
                wg6Var.G();
                return;
            case 5:
                wg6Var.B();
                return;
            case 6:
                if (!wg6Var.w) {
                    wg6Var.x();
                    return;
                }
                return;
            case 8:
                wg6Var.A();
                return;
            default:
                wg6Var.f();
                return;
        }
    }
}

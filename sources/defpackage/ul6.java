package defpackage;
public final class ul6 implements Runnable {
    public final byte a;
    public final wl6 b;

    public ul6(wl6 wl6Var, byte b) {
        this.a = b;
        this.b = wl6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wl6 wl6Var = this.b;
        switch (b) {
            case 0:
                wl6Var.u();
                v18.f(wl6Var.e).k(178, Long.valueOf(wl6Var.s.id));
                wl6Var.E(true);
                return;
            case 1:
                wl6Var.A();
                return;
            case 2:
                wl6Var.B();
                return;
            case 3:
                v18.f(wl6Var.e).k(178, Long.valueOf(wl6Var.j()));
                return;
            case 4:
            case 7:
                wl6Var.G();
                return;
            case 5:
                wl6Var.B();
                return;
            case 6:
                if (!wl6Var.w) {
                    wl6Var.x();
                    return;
                }
                return;
            case 8:
                wl6Var.A();
                return;
            default:
                wl6Var.f();
                return;
        }
    }
}

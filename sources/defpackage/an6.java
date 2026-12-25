package defpackage;
public final class an6 implements Runnable {
    public final byte a;
    public final cn6 b;

    public an6(cn6 cn6Var, byte b) {
        this.a = b;
        this.b = cn6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cn6 cn6Var = this.b;
        switch (b) {
            case 0:
                cn6Var.u();
                v28.f(cn6Var.e).k(178, Long.valueOf(cn6Var.s.id));
                cn6Var.E(true);
                return;
            case 1:
                cn6Var.A();
                return;
            case 2:
                cn6Var.B();
                return;
            case 3:
                v28.f(cn6Var.e).k(178, Long.valueOf(cn6Var.j()));
                return;
            case 4:
            case 7:
                cn6Var.G();
                return;
            case 5:
                cn6Var.B();
                return;
            case 6:
                if (!cn6Var.w) {
                    cn6Var.x();
                    return;
                }
                return;
            case 8:
                cn6Var.A();
                return;
            default:
                cn6Var.f();
                return;
        }
    }
}

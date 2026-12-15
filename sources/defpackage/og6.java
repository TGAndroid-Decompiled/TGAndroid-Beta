package defpackage;
public final class og6 implements Runnable {
    public final byte a;
    public final qg6 b;

    public og6(qg6 qg6Var, byte b) {
        this.a = b;
        this.b = qg6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qg6 qg6Var = this.b;
        switch (b) {
            case 0:
                qg6Var.u();
                sv7.f(qg6Var.e).k(178, Long.valueOf(qg6Var.s.id));
                qg6Var.E(true);
                return;
            case 1:
                qg6Var.A();
                return;
            case 2:
                qg6Var.B();
                return;
            case 3:
                sv7.f(qg6Var.e).k(178, Long.valueOf(qg6Var.j()));
                return;
            case 4:
            case 7:
                qg6Var.G();
                return;
            case 5:
                qg6Var.B();
                return;
            case 6:
                if (!qg6Var.w) {
                    qg6Var.x();
                    return;
                }
                return;
            case 8:
                qg6Var.A();
                return;
            default:
                qg6Var.f();
                return;
        }
    }
}

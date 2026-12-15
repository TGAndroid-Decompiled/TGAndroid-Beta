package defpackage;
public final class ng6 implements Runnable {
    public final byte a;
    public final pg6 b;

    public ng6(pg6 pg6Var, byte b) {
        this.a = b;
        this.b = pg6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pg6 pg6Var = this.b;
        switch (b) {
            case 0:
                pg6Var.u();
                rv7.f(pg6Var.e).k(178, Long.valueOf(pg6Var.s.id));
                pg6Var.E(true);
                return;
            case 1:
                pg6Var.A();
                return;
            case 2:
                pg6Var.B();
                return;
            case 3:
                rv7.f(pg6Var.e).k(178, Long.valueOf(pg6Var.j()));
                return;
            case 4:
            case 7:
                pg6Var.G();
                return;
            case 5:
                pg6Var.B();
                return;
            case 6:
                if (!pg6Var.w) {
                    pg6Var.x();
                    return;
                }
                return;
            case 8:
                pg6Var.A();
                return;
            default:
                pg6Var.f();
                return;
        }
    }
}

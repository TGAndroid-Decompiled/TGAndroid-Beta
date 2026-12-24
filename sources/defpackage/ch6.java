package defpackage;
public final class ch6 implements Runnable {
    public final byte a;
    public final eh6 b;

    public ch6(eh6 eh6Var, byte b) {
        this.a = b;
        this.b = eh6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eh6 eh6Var = this.b;
        switch (b) {
            case 0:
                eh6Var.u();
                xw7.f(eh6Var.e).k(178, Long.valueOf(eh6Var.s.id));
                eh6Var.E(true);
                return;
            case 1:
                eh6Var.A();
                return;
            case 2:
                eh6Var.B();
                return;
            case 3:
                xw7.f(eh6Var.e).k(178, Long.valueOf(eh6Var.j()));
                return;
            case 4:
            case 7:
                eh6Var.G();
                return;
            case 5:
                eh6Var.B();
                return;
            case 6:
                if (!eh6Var.w) {
                    eh6Var.x();
                    return;
                }
                return;
            case 8:
                eh6Var.A();
                return;
            default:
                eh6Var.f();
                return;
        }
    }
}

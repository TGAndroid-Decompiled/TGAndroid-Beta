package defpackage;
public final class dc6 implements Runnable {
    public final byte a;
    public final fc6 b;

    public dc6(fc6 fc6Var, byte b) {
        this.a = b;
        this.b = fc6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fc6 fc6Var = this.b;
        switch (b) {
            case 0:
                fc6Var.u();
                lq7.f(fc6Var.e).k(176, Long.valueOf(fc6Var.s.id));
                fc6Var.E(true);
                return;
            case 1:
                fc6Var.A();
                return;
            case 2:
                fc6Var.B();
                return;
            case 3:
                lq7.f(fc6Var.e).k(176, Long.valueOf(fc6Var.j()));
                return;
            case 4:
            case 7:
                fc6Var.G();
                return;
            case 5:
                fc6Var.B();
                return;
            case 6:
                if (!fc6Var.w) {
                    fc6Var.x();
                    return;
                }
                return;
            case 8:
                fc6Var.A();
                return;
            default:
                fc6Var.f();
                return;
        }
    }
}

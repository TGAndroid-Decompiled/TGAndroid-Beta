package defpackage;
public final class ad6 implements Runnable {
    public final byte a;
    public final cd6 b;

    public ad6(cd6 cd6Var, byte b) {
        this.a = b;
        this.b = cd6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cd6 cd6Var = this.b;
        switch (b) {
            case 0:
                cd6Var.u();
                or7.f(cd6Var.e).k(176, Long.valueOf(cd6Var.s.id));
                cd6Var.E(true);
                return;
            case 1:
                cd6Var.A();
                return;
            case 2:
                cd6Var.B();
                return;
            case 3:
                or7.f(cd6Var.e).k(176, Long.valueOf(cd6Var.j()));
                return;
            case 4:
            case 7:
                cd6Var.G();
                return;
            case 5:
                cd6Var.B();
                return;
            case 6:
                if (!cd6Var.w) {
                    cd6Var.x();
                    return;
                }
                return;
            case 8:
                cd6Var.A();
                return;
            default:
                cd6Var.f();
                return;
        }
    }
}

package defpackage;
public final class bd6 implements Runnable {
    public final byte a;
    public final dd6 b;

    public bd6(dd6 dd6Var, byte b) {
        this.a = b;
        this.b = dd6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dd6 dd6Var = this.b;
        switch (b) {
            case 0:
                dd6Var.u();
                nr7.f(dd6Var.e).k(176, Long.valueOf(dd6Var.s.id));
                dd6Var.E(true);
                return;
            case 1:
                dd6Var.A();
                return;
            case 2:
                dd6Var.B();
                return;
            case 3:
                nr7.f(dd6Var.e).k(176, Long.valueOf(dd6Var.j()));
                return;
            case 4:
            case 7:
                dd6Var.G();
                return;
            case 5:
                dd6Var.B();
                return;
            case 6:
                if (!dd6Var.w) {
                    dd6Var.x();
                    return;
                }
                return;
            case 8:
                dd6Var.A();
                return;
            default:
                dd6Var.f();
                return;
        }
    }
}

package defpackage;
public final class ub6 implements Runnable {
    public final byte a;
    public final wb6 b;

    public ub6(wb6 wb6Var, byte b) {
        this.a = b;
        this.b = wb6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wb6 wb6Var = this.b;
        switch (b) {
            case 0:
                wb6Var.u();
                op7.f(wb6Var.e).k(176, Long.valueOf(wb6Var.s.id));
                wb6Var.E(true);
                return;
            case 1:
                wb6Var.A();
                return;
            case 2:
                wb6Var.B();
                return;
            case 3:
                op7.f(wb6Var.e).k(176, Long.valueOf(wb6Var.j()));
                return;
            case 4:
            case 7:
                wb6Var.G();
                return;
            case 5:
                wb6Var.B();
                return;
            case 6:
                if (!wb6Var.w) {
                    wb6Var.x();
                    return;
                }
                return;
            case 8:
                wb6Var.A();
                return;
            default:
                wb6Var.f();
                return;
        }
    }
}

package defpackage;
public final class dn6 implements Runnable {
    public final byte a;
    public final fn6 b;

    public dn6(fn6 fn6Var, byte b) {
        this.a = b;
        this.b = fn6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fn6 fn6Var = this.b;
        switch (b) {
            case 0:
                fn6Var.u();
                j38.f(fn6Var.e).k(178, Long.valueOf(fn6Var.s.id));
                fn6Var.E(true);
                return;
            case 1:
                fn6Var.A();
                return;
            case 2:
                fn6Var.B();
                return;
            case 3:
                j38.f(fn6Var.e).k(178, Long.valueOf(fn6Var.j()));
                return;
            case 4:
            case 7:
                fn6Var.G();
                return;
            case 5:
                fn6Var.B();
                return;
            case 6:
                if (!fn6Var.w) {
                    fn6Var.x();
                    return;
                }
                return;
            case 8:
                fn6Var.A();
                return;
            default:
                fn6Var.f();
                return;
        }
    }
}

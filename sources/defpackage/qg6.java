package defpackage;
public final class qg6 implements Runnable {
    public final byte a;
    public final sg6 b;

    public qg6(sg6 sg6Var, byte b) {
        this.a = b;
        this.b = sg6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sg6 sg6Var = this.b;
        switch (b) {
            case 0:
                sg6Var.u();
                yv7.f(sg6Var.e).k(178, Long.valueOf(sg6Var.s.id));
                sg6Var.E(true);
                return;
            case 1:
                sg6Var.A();
                return;
            case 2:
                sg6Var.B();
                return;
            case 3:
                yv7.f(sg6Var.e).k(178, Long.valueOf(sg6Var.j()));
                return;
            case 4:
            case 7:
                sg6Var.G();
                return;
            case 5:
                sg6Var.B();
                return;
            case 6:
                if (!sg6Var.w) {
                    sg6Var.x();
                    return;
                }
                return;
            case 8:
                sg6Var.A();
                return;
            default:
                sg6Var.f();
                return;
        }
    }
}

package defpackage;
public final class ge6 implements Runnable {
    public final byte a;
    public final ie6 b;

    public ge6(ie6 ie6Var, byte b) {
        this.a = b;
        this.b = ie6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ie6 ie6Var = this.b;
        switch (b) {
            case 0:
                ie6Var.u();
                rt7.f(ie6Var.e).k(178, Long.valueOf(ie6Var.s.id));
                ie6Var.E(true);
                return;
            case 1:
                ie6Var.A();
                return;
            case 2:
                ie6Var.B();
                return;
            case 3:
                rt7.f(ie6Var.e).k(178, Long.valueOf(ie6Var.j()));
                return;
            case 4:
            case 7:
                ie6Var.G();
                return;
            case 5:
                ie6Var.B();
                return;
            case 6:
                if (!ie6Var.w) {
                    ie6Var.x();
                    return;
                }
                return;
            case 8:
                ie6Var.A();
                return;
            default:
                ie6Var.f();
                return;
        }
    }
}

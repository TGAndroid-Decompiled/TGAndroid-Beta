package defpackage;
public final class gd6 implements Runnable {
    public final byte a;
    public final id6 b;

    public gd6(id6 id6Var, byte b) {
        this.a = b;
        this.b = id6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        id6 id6Var = this.b;
        switch (b) {
            case 0:
                id6Var.u();
                ws7.f(id6Var.e).k(178, Long.valueOf(id6Var.s.id));
                id6Var.E(true);
                return;
            case 1:
                id6Var.A();
                return;
            case 2:
                id6Var.B();
                return;
            case 3:
                ws7.f(id6Var.e).k(178, Long.valueOf(id6Var.j()));
                return;
            case 4:
                if (!id6Var.w) {
                    id6Var.x();
                    return;
                }
                return;
            case 5:
            case 7:
                id6Var.G();
                return;
            case 6:
                id6Var.A();
                return;
            case 8:
                id6Var.B();
                return;
            default:
                id6Var.f();
                return;
        }
    }
}

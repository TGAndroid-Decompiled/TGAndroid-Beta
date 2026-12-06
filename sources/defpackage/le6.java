package defpackage;
public final class le6 implements Runnable {
    public final byte a;
    public final ne6 b;

    public le6(ne6 ne6Var, byte b) {
        this.a = b;
        this.b = ne6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ne6 ne6Var = this.b;
        switch (b) {
            case 0:
                ne6Var.u();
                yt7.f(ne6Var.e).k(178, Long.valueOf(ne6Var.s.id));
                ne6Var.E(true);
                return;
            case 1:
                ne6Var.A();
                return;
            case 2:
                ne6Var.B();
                return;
            case 3:
                yt7.f(ne6Var.e).k(178, Long.valueOf(ne6Var.j()));
                return;
            case 4:
            case 7:
                ne6Var.G();
                return;
            case 5:
                ne6Var.B();
                return;
            case 6:
                if (!ne6Var.w) {
                    ne6Var.x();
                    return;
                }
                return;
            case 8:
                ne6Var.A();
                return;
            default:
                ne6Var.f();
                return;
        }
    }
}

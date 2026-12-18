package defpackage;
public final class gt4 implements Runnable {
    public final byte a;
    public final nt4 b;

    public gt4(nt4 nt4Var, byte b) {
        this.a = b;
        this.b = nt4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nt4 nt4Var = this.b;
        switch (b) {
            case 0:
                nt4Var.t();
                if (nt4Var.b.g()) {
                    cm.g3(this, 500L);
                    return;
                }
                return;
            default:
                if (nt4Var.b.A()) {
                    cm.g3(this, 1500L);
                    return;
                }
                nt4Var.y = false;
                nt4Var.q(false);
                nt4Var.A = false;
                return;
        }
    }
}

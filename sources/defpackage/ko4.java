package defpackage;
public final class ko4 implements Runnable {
    public final byte a;
    public final ro4 b;

    public ko4(ro4 ro4Var, byte b) {
        this.a = b;
        this.b = ro4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ro4 ro4Var = this.b;
        switch (b) {
            case 0:
                ro4Var.t();
                if (ro4Var.b.g()) {
                    pl.f3(this, 500L);
                    return;
                }
                return;
            default:
                if (ro4Var.b.D()) {
                    pl.f3(this, 1500L);
                    return;
                }
                ro4Var.x = false;
                ro4Var.q(false);
                ro4Var.z = false;
                return;
        }
    }
}

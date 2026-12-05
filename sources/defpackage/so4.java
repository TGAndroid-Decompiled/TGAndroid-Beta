package defpackage;
public final class so4 implements Runnable {
    public final byte a;
    public final zo4 b;

    public so4(zo4 zo4Var, byte b) {
        this.a = b;
        this.b = zo4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zo4 zo4Var = this.b;
        switch (b) {
            case 0:
                zo4Var.t();
                if (zo4Var.b.g()) {
                    pl.f3(this, 500L);
                    return;
                }
                return;
            default:
                if (zo4Var.b.B()) {
                    pl.f3(this, 1500L);
                    return;
                }
                zo4Var.x = false;
                zo4Var.q(false);
                zo4Var.z = false;
                return;
        }
    }
}

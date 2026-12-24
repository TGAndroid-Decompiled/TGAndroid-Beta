package defpackage;
public final class mu4 implements Runnable {
    public final byte a;
    public final su4 b;

    public mu4(su4 su4Var, byte b) {
        this.a = b;
        this.b = su4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        su4 su4Var = this.b;
        switch (b) {
            case 0:
                su4Var.t();
                if (su4Var.b.g()) {
                    cn.h3(this, 500L);
                    return;
                }
                return;
            default:
                if (su4Var.b.B()) {
                    cn.h3(this, 1500L);
                    return;
                }
                su4Var.y = false;
                su4Var.q(false);
                su4Var.A = false;
                return;
        }
    }
}

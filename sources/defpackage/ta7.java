package defpackage;
public final class ta7 implements Runnable {
    public final byte a;
    public final ua7 b;

    public ta7(ua7 ua7Var, byte b) {
        this.a = b;
        this.b = ua7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ua7 ua7Var = this.b;
        switch (b) {
            case 0:
                if (ua7Var.W != -1) {
                    ru7.f(ua7Var.Y.d0.x).j(ua7Var.W);
                    ua7Var.W = -1;
                    return;
                }
                return;
            case 1:
                ua7Var.Y.i();
                return;
            default:
                if (ua7Var.W != -1) {
                    ru7.f(ua7Var.Y.d0.x).j(ua7Var.W);
                    ua7Var.W = -1;
                    return;
                }
                return;
        }
    }
}

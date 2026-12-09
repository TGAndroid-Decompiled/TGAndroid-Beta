package defpackage;
public final class gb7 implements Runnable {
    public final byte a;
    public final hb7 b;

    public gb7(hb7 hb7Var, byte b) {
        this.a = b;
        this.b = hb7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hb7 hb7Var = this.b;
        switch (b) {
            case 0:
                if (hb7Var.W != -1) {
                    dv7.f(hb7Var.Y.d0.x).j(hb7Var.W);
                    hb7Var.W = -1;
                    return;
                }
                return;
            case 1:
                hb7Var.Y.i();
                return;
            default:
                if (hb7Var.W != -1) {
                    dv7.f(hb7Var.Y.d0.x).j(hb7Var.W);
                    hb7Var.W = -1;
                    return;
                }
                return;
        }
    }
}

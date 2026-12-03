package defpackage;
public final class io4 implements Runnable {
    public final byte a;
    public final po4 b;

    public io4(po4 po4Var, byte b) {
        this.a = b;
        this.b = po4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        po4 po4Var = this.b;
        switch (b) {
            case 0:
                po4Var.t();
                if (po4Var.b.g()) {
                    ol.e3(this, 500L);
                    return;
                }
                return;
            default:
                if (po4Var.b.D()) {
                    ol.e3(this, 1500L);
                    return;
                }
                po4Var.x = false;
                po4Var.q(false);
                po4Var.z = false;
                return;
        }
    }
}

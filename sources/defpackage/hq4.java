package defpackage;
public final class hq4 implements Runnable {
    public final byte a;
    public final oq4 b;

    public hq4(oq4 oq4Var, byte b) {
        this.a = b;
        this.b = oq4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oq4 oq4Var = this.b;
        switch (b) {
            case 0:
                oq4Var.t();
                if (oq4Var.b.g()) {
                    nm.i3(this, 500L);
                    return;
                }
                return;
            default:
                if (oq4Var.b.z()) {
                    nm.i3(this, 1500L);
                    return;
                }
                oq4Var.y = false;
                oq4Var.q(false);
                oq4Var.A = false;
                return;
        }
    }
}

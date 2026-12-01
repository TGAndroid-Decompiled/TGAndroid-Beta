package defpackage;
public final class pn4 implements Runnable {
    public final byte a;
    public final xn4 b;

    public pn4(xn4 xn4Var, byte b) {
        this.a = b;
        this.b = xn4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xn4 xn4Var = this.b;
        switch (b) {
            case 0:
                xn4Var.t();
                if (xn4Var.b.g()) {
                    gl.e3(this, 500L);
                    return;
                }
                return;
            default:
                if (xn4Var.b.D()) {
                    gl.e3(this, 1500L);
                    return;
                }
                xn4Var.x = false;
                xn4Var.q(false);
                xn4Var.z = false;
                return;
        }
    }
}

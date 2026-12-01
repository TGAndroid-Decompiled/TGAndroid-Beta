package defpackage;
public final class on4 implements Runnable {
    public final byte a;
    public final wn4 b;

    public on4(wn4 wn4Var, byte b) {
        this.a = b;
        this.b = wn4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wn4 wn4Var = this.b;
        switch (b) {
            case 0:
                wn4Var.t();
                if (wn4Var.b.g()) {
                    gl.e3(this, 500L);
                    return;
                }
                return;
            default:
                if (wn4Var.b.D()) {
                    gl.e3(this, 1500L);
                    return;
                }
                wn4Var.x = false;
                wn4Var.q(false);
                wn4Var.z = false;
                return;
        }
    }
}

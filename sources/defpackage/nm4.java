package defpackage;
public final class nm4 implements Runnable {
    public final byte a;
    public final um4 b;

    public nm4(um4 um4Var, byte b) {
        this.a = b;
        this.b = um4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        um4 um4Var = this.b;
        switch (b) {
            case 0:
                um4Var.t();
                if (um4Var.b.i()) {
                    gl.e3(this, 500L);
                    return;
                }
                return;
            default:
                if (um4Var.b.H()) {
                    gl.e3(this, 1500L);
                    return;
                }
                um4Var.x = false;
                um4Var.q(false);
                um4Var.z = false;
                return;
        }
    }
}

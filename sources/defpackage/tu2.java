package defpackage;
public final class tu2 implements Runnable {
    public final byte a;
    public final fv2 b;

    public tu2(fv2 fv2Var, byte b) {
        this.a = b;
        this.b = fv2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fv2 fv2Var = this.b;
        switch (b) {
            case 0:
                fv2Var.e0();
                return;
            case 1:
                if (fv2Var.K) {
                    fv2Var.d.d.requestFocus();
                    gl.F3(fv2Var.d.d);
                    return;
                }
                return;
            default:
                fv2Var.presentFragment(ov1.ga(fv2Var.I), true);
                return;
        }
    }
}

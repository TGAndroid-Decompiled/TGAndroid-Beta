package defpackage;
public final class k82 implements Runnable {
    public final byte a;
    public final hv3 b;

    public k82(hv3 hv3Var, byte b) {
        this.a = b;
        this.b = hv3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hv3 hv3Var = this.b;
        switch (b) {
            case 0:
                gv3 gv3Var = hv3Var.d;
                gv3Var.requestFocus();
                gl.F3(gv3Var);
                return;
            default:
                gl.u1(hv3Var.d);
                return;
        }
    }
}

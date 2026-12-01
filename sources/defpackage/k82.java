package defpackage;
public final class k82 implements Runnable {
    public final byte a;
    public final iv3 b;

    public k82(iv3 iv3Var, byte b) {
        this.a = b;
        this.b = iv3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iv3 iv3Var = this.b;
        switch (b) {
            case 0:
                hv3 hv3Var = iv3Var.d;
                hv3Var.requestFocus();
                gl.F3(hv3Var);
                return;
            default:
                gl.u1(iv3Var.d);
                return;
        }
    }
}

package defpackage;
public final class s86 implements Runnable {
    public final byte a;
    public final z86 b;

    public s86(z86 z86Var, byte b) {
        this.a = b;
        this.b = z86Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z86 z86Var = this.b;
        switch (b) {
            case 0:
                y01.u(z86Var.getParentActivity(), ve6.M0(2131745875, null));
                return;
            case 1:
                z86Var.r.d.requestFocus();
                gl.F3(z86Var.r.d);
                return;
            default:
                z86Var.r.d.clearFocus();
                gl.u1(z86Var.r.d);
                return;
        }
    }
}

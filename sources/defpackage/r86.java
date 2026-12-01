package defpackage;
public final class r86 implements Runnable {
    public final byte a;
    public final y86 b;

    public r86(y86 y86Var, byte b) {
        this.a = b;
        this.b = y86Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y86 y86Var = this.b;
        switch (b) {
            case 0:
                y01.u(y86Var.getParentActivity(), ue6.M0(2131745875, null));
                return;
            case 1:
                y86Var.r.d.requestFocus();
                gl.F3(y86Var.r.d);
                return;
            default:
                y86Var.r.d.clearFocus();
                gl.u1(y86Var.r.d);
                return;
        }
    }
}

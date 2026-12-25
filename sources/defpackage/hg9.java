package defpackage;
public final class hg9 implements Runnable {
    public final byte a;
    public final ng9 b;

    public hg9(ng9 ng9Var, byte b) {
        this.a = b;
        this.b = ng9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ng9 ng9Var = this.b;
        switch (b) {
            case 0:
                if (ng9Var.h == null && ng9Var.d != null && !ng9Var.isFinished && ng9Var.getParentActivity() != null) {
                    ng9Var.n0(ng9Var.d.H0(), 0.0f, true);
                    ng9Var.h.setVisibility(4);
                    o54 o54Var = ng9Var.y;
                    if (o54Var != null) {
                        o54Var.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                o54 o54Var2 = ng9Var.y;
                if (o54Var2 != null) {
                    o54Var2.invalidate();
                }
                ng9Var.v0();
                return;
            default:
                ng9Var.s0();
                return;
        }
    }
}

package defpackage;
public final class oa9 implements Runnable {
    public final byte a;
    public final sa9 b;

    public oa9(sa9 sa9Var, byte b) {
        this.a = b;
        this.b = sa9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sa9 sa9Var = this.b;
        switch (b) {
            case 0:
                if (sa9Var.h == null && sa9Var.d != null && !sa9Var.isFinished && sa9Var.getParentActivity() != null) {
                    sa9Var.g0(sa9Var.d.H0(), 0.0f, true);
                    sa9Var.h.setVisibility(4);
                    n14 n14Var = sa9Var.y;
                    if (n14Var != null) {
                        n14Var.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                n14 n14Var2 = sa9Var.y;
                if (n14Var2 != null) {
                    n14Var2.invalidate();
                }
                sa9Var.n0();
                return;
            default:
                sa9Var.l0();
                return;
        }
    }
}

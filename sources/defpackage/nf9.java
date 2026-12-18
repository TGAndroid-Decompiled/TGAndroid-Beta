package defpackage;
public final class nf9 implements Runnable {
    public final byte a;
    public final tf9 b;

    public nf9(tf9 tf9Var, byte b) {
        this.a = b;
        this.b = tf9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tf9 tf9Var = this.b;
        switch (b) {
            case 0:
                if (tf9Var.h == null && tf9Var.d != null && !tf9Var.isFinished && tf9Var.getParentActivity() != null) {
                    tf9Var.n0(tf9Var.d.H0(), 0.0f, true);
                    tf9Var.h.setVisibility(4);
                    j44 j44Var = tf9Var.y;
                    if (j44Var != null) {
                        j44Var.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                j44 j44Var2 = tf9Var.y;
                if (j44Var2 != null) {
                    j44Var2.invalidate();
                }
                tf9Var.u0();
                return;
            default:
                tf9Var.s0();
                return;
        }
    }
}

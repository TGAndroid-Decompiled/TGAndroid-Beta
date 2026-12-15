package defpackage;
public final class q89 implements Runnable {
    public final byte a;
    public final v89 b;

    public q89(v89 v89Var, byte b) {
        this.a = b;
        this.b = v89Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v89 v89Var = this.b;
        switch (b) {
            case 0:
                if (v89Var.h == null && v89Var.d != null && !v89Var.isFinished && v89Var.getParentActivity() != null) {
                    v89Var.h0(v89Var.d.H0(), 0.0f, true);
                    v89Var.h.setVisibility(4);
                    n14 n14Var = v89Var.y;
                    if (n14Var != null) {
                        n14Var.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                n14 n14Var2 = v89Var.y;
                if (n14Var2 != null) {
                    n14Var2.invalidate();
                }
                v89Var.o0();
                return;
            default:
                v89Var.m0();
                return;
        }
    }
}

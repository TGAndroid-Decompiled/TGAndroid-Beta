package defpackage;
public final class n89 implements Runnable {
    public final byte a;
    public final s89 b;

    public n89(s89 s89Var, byte b) {
        this.a = b;
        this.b = s89Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s89 s89Var = this.b;
        switch (b) {
            case 0:
                if (s89Var.h == null && s89Var.d != null && !s89Var.isFinished && s89Var.getParentActivity() != null) {
                    s89Var.h0(s89Var.d.H0(), 0.0f, true);
                    s89Var.h.setVisibility(4);
                    l14 l14Var = s89Var.y;
                    if (l14Var != null) {
                        l14Var.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                l14 l14Var2 = s89Var.y;
                if (l14Var2 != null) {
                    l14Var2.invalidate();
                }
                s89Var.o0();
                return;
            default:
                s89Var.m0();
                return;
        }
    }
}

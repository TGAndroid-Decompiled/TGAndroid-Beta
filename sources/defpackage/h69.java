package defpackage;
public final class h69 implements Runnable {
    public final byte a;
    public final l69 b;

    public h69(l69 l69Var, byte b) {
        this.a = b;
        this.b = l69Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l69 l69Var = this.b;
        switch (b) {
            case 0:
                if (l69Var.h == null && l69Var.d != null && !l69Var.isFinished && l69Var.getParentActivity() != null) {
                    l69Var.g0(l69Var.d.H0(), 0.0f, true);
                    l69Var.h.setVisibility(4);
                    r04 r04Var = l69Var.y;
                    if (r04Var != null) {
                        r04Var.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                r04 r04Var2 = l69Var.y;
                if (r04Var2 != null) {
                    r04Var2.invalidate();
                }
                l69Var.n0();
                return;
            default:
                l69Var.l0();
                return;
        }
    }
}

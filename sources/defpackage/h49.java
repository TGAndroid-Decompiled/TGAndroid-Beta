package defpackage;
public final class h49 implements Runnable {
    public final byte a;
    public final l49 b;

    public h49(l49 l49Var, byte b) {
        this.a = b;
        this.b = l49Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l49 l49Var = this.b;
        switch (b) {
            case 0:
                if (l49Var.h == null && l49Var.d != null && !l49Var.isFinished && l49Var.getParentActivity() != null) {
                    l49Var.g0(l49Var.d.H0(), 0.0f, true);
                    l49Var.h.setVisibility(4);
                    vz3 vz3Var = l49Var.y;
                    if (vz3Var != null) {
                        vz3Var.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                vz3 vz3Var2 = l49Var.y;
                if (vz3Var2 != null) {
                    vz3Var2.invalidate();
                }
                l49Var.n0();
                return;
            default:
                l49Var.l0();
                return;
        }
    }
}

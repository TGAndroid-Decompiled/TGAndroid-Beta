package defpackage;
public final class p49 implements Runnable {
    public final byte a;
    public final t49 b;

    public p49(t49 t49Var, byte b) {
        this.a = b;
        this.b = t49Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t49 t49Var = this.b;
        switch (b) {
            case 0:
                if (t49Var.h == null && t49Var.d != null && !t49Var.isFinished && t49Var.getParentActivity() != null) {
                    t49Var.n0(t49Var.d.H0(), 0.0f, true);
                    t49Var.h.setVisibility(4);
                    n04 n04Var = t49Var.y;
                    if (n04Var != null) {
                        n04Var.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                n04 n04Var2 = t49Var.y;
                if (n04Var2 != null) {
                    n04Var2.invalidate();
                }
                t49Var.u0();
                return;
            default:
                t49Var.s0();
                return;
        }
    }
}

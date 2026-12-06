package defpackage;
public final class q69 implements Runnable {
    public final byte a;
    public final u69 b;

    public q69(u69 u69Var, byte b) {
        this.a = b;
        this.b = u69Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u69 u69Var = this.b;
        switch (b) {
            case 0:
                if (u69Var.h == null && u69Var.d != null && !u69Var.isFinished && u69Var.getParentActivity() != null) {
                    u69Var.g0(u69Var.d.H0(), 0.0f, true);
                    u69Var.h.setVisibility(4);
                    v04 v04Var = u69Var.y;
                    if (v04Var != null) {
                        v04Var.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                v04 v04Var2 = u69Var.y;
                if (v04Var2 != null) {
                    v04Var2.invalidate();
                }
                u69Var.n0();
                return;
            default:
                u69Var.l0();
                return;
        }
    }
}

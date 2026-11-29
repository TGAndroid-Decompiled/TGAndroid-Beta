package defpackage;
public final class c29 implements Runnable {
    public final byte a;
    public final i29 b;

    public c29(i29 i29Var, byte b) {
        this.a = b;
        this.b = i29Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i29 i29Var = this.b;
        switch (b) {
            case 0:
                if (i29Var.h == null && i29Var.d != null && !i29Var.isFinished && i29Var.getParentActivity() != null) {
                    i29Var.g0(i29Var.d.H0(), 0.0f, true);
                    i29Var.h.setVisibility(4);
                    sz3 sz3Var = i29Var.y;
                    if (sz3Var != null) {
                        sz3Var.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                sz3 sz3Var2 = i29Var.y;
                if (sz3Var2 != null) {
                    sz3Var2.invalidate();
                }
                i29Var.n0();
                return;
            default:
                i29Var.l0();
                return;
        }
    }
}

package defpackage;
public final class r89 implements Runnable {
    public final byte a;
    public final w89 b;

    public r89(w89 w89Var, byte b) {
        this.a = b;
        this.b = w89Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w89 w89Var = this.b;
        switch (b) {
            case 0:
                if (w89Var.h == null && w89Var.d != null && !w89Var.isFinished && w89Var.getParentActivity() != null) {
                    w89Var.h0(w89Var.d.H0(), 0.0f, true);
                    w89Var.h.setVisibility(4);
                    o14 o14Var = w89Var.y;
                    if (o14Var != null) {
                        o14Var.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                o14 o14Var2 = w89Var.y;
                if (o14Var2 != null) {
                    o14Var2.invalidate();
                }
                w89Var.o0();
                return;
            default:
                w89Var.m0();
                return;
        }
    }
}

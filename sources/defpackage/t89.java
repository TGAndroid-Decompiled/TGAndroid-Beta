package defpackage;
public final class t89 implements Runnable {
    public final byte a;
    public final y89 b;

    public t89(y89 y89Var, byte b) {
        this.a = b;
        this.b = y89Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y89 y89Var = this.b;
        switch (b) {
            case 0:
                if (y89Var.h == null && y89Var.d != null && !y89Var.isFinished && y89Var.getParentActivity() != null) {
                    y89Var.h0(y89Var.d.H0(), 0.0f, true);
                    y89Var.h.setVisibility(4);
                    o14 o14Var = y89Var.y;
                    if (o14Var != null) {
                        o14Var.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                o14 o14Var2 = y89Var.y;
                if (o14Var2 != null) {
                    o14Var2.invalidate();
                }
                y89Var.o0();
                return;
            default:
                y89Var.m0();
                return;
        }
    }
}

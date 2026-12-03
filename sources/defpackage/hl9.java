package defpackage;
public final class hl9 implements Runnable {
    public final byte a;
    public final ml9 b;

    public hl9(ml9 ml9Var, byte b) {
        this.a = b;
        this.b = ml9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ml9 ml9Var = this.b;
        switch (b) {
            case 0:
                lo9 lo9Var = ml9Var.M2;
                if (lo9Var != null && ml9Var.g2 != null) {
                    ml9Var.N2 = true;
                    lo9Var.b().a.m(false);
                    try {
                        ml9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((wm9) ml9Var.g2).a(ml9Var, ml9Var.M2, true);
                    return;
                }
                return;
            case 1:
                ml9Var.L();
                return;
            default:
                ml9Var.Q();
                return;
        }
    }
}

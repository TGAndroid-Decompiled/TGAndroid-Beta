package defpackage;
public final class qi9 implements Runnable {
    public final byte a;
    public final vi9 b;

    public qi9(vi9 vi9Var, byte b) {
        this.a = b;
        this.b = vi9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vi9 vi9Var = this.b;
        switch (b) {
            case 0:
                vl9 vl9Var = vi9Var.M2;
                if (vl9Var != null && vi9Var.g2 != null) {
                    vi9Var.N2 = true;
                    vl9Var.b().a.n(false);
                    try {
                        vi9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((gk9) vi9Var.g2).a(vi9Var, vi9Var.M2, true);
                    return;
                }
                return;
            case 1:
                vi9Var.K();
                return;
            default:
                vi9Var.P();
                return;
        }
    }
}

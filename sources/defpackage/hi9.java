package defpackage;
public final class hi9 implements Runnable {
    public final byte a;
    public final mi9 b;

    public hi9(mi9 mi9Var, byte b) {
        this.a = b;
        this.b = mi9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mi9 mi9Var = this.b;
        switch (b) {
            case 0:
                ll9 ll9Var = mi9Var.M2;
                if (ll9Var != null && mi9Var.g2 != null) {
                    mi9Var.N2 = true;
                    ll9Var.b().a.m(false);
                    try {
                        mi9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((wj9) mi9Var.g2).a(mi9Var, mi9Var.M2, true);
                    return;
                }
                return;
            case 1:
                mi9Var.K();
                return;
            default:
                mi9Var.P();
                return;
        }
    }
}

package defpackage;
public final class ck9 implements Runnable {
    public final byte a;
    public final gk9 b;

    public ck9(gk9 gk9Var, byte b) {
        this.a = b;
        this.b = gk9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gk9 gk9Var = this.b;
        switch (b) {
            case 0:
                cn9 cn9Var = gk9Var.P2;
                if (cn9Var != null && gk9Var.j2 != null) {
                    gk9Var.Q2 = true;
                    cn9Var.b().a.m(false);
                    try {
                        gk9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((pl9) gk9Var.j2).a(gk9Var, gk9Var.P2, true);
                    return;
                }
                return;
            case 1:
                gk9Var.L();
                return;
            default:
                gk9Var.Q();
                return;
        }
    }
}

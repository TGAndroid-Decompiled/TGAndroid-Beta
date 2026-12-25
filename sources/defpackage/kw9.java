package defpackage;
public final class kw9 implements Runnable {
    public final byte a;
    public final pw9 b;

    public kw9(pw9 pw9Var, byte b) {
        this.a = b;
        this.b = pw9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pw9 pw9Var = this.b;
        switch (b) {
            case 0:
                oz9 oz9Var = pw9Var.P2;
                if (oz9Var != null && pw9Var.j2 != null) {
                    pw9Var.Q2 = true;
                    oz9Var.b().a.m(false);
                    try {
                        pw9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((ay9) pw9Var.j2).a(pw9Var, pw9Var.P2, true);
                    return;
                }
                return;
            case 1:
                pw9Var.L();
                return;
            default:
                pw9Var.Q();
                return;
        }
    }
}

package defpackage;
public final class ok9 implements Runnable {
    public final byte a;
    public final tk9 b;

    public ok9(tk9 tk9Var, byte b) {
        this.a = b;
        this.b = tk9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tk9 tk9Var = this.b;
        switch (b) {
            case 0:
                sn9 sn9Var = tk9Var.M2;
                if (sn9Var != null && tk9Var.g2 != null) {
                    tk9Var.N2 = true;
                    sn9Var.b().a.n(false);
                    try {
                        tk9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((dm9) tk9Var.g2).a(tk9Var, tk9Var.M2, true);
                    return;
                }
                return;
            case 1:
                tk9Var.K();
                return;
            default:
                tk9Var.P();
                return;
        }
    }
}

package defpackage;
public final class om9 implements Runnable {
    public final byte a;
    public final tm9 b;

    public om9(tm9 tm9Var, byte b) {
        this.a = b;
        this.b = tm9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tm9 tm9Var = this.b;
        switch (b) {
            case 0:
                rp9 rp9Var = tm9Var.M2;
                if (rp9Var != null && tm9Var.g2 != null) {
                    tm9Var.N2 = true;
                    rp9Var.b().a.m(false);
                    try {
                        tm9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((do9) tm9Var.g2).a(tm9Var, tm9Var.M2, true);
                    return;
                }
                return;
            case 1:
                tm9Var.L();
                return;
            default:
                tm9Var.Q();
                return;
        }
    }
}

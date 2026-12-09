package defpackage;
public final class tn9 implements Runnable {
    public final byte a;
    public final yn9 b;

    public tn9(yn9 yn9Var, byte b) {
        this.a = b;
        this.b = yn9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yn9 yn9Var = this.b;
        switch (b) {
            case 0:
                xq9 xq9Var = yn9Var.M2;
                if (xq9Var != null && yn9Var.g2 != null) {
                    yn9Var.N2 = true;
                    xq9Var.b().a.n(false);
                    try {
                        yn9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((ip9) yn9Var.g2).a(yn9Var, yn9Var.M2, true);
                    return;
                }
                return;
            case 1:
                yn9Var.L();
                return;
            default:
                yn9Var.Q();
                return;
        }
    }
}

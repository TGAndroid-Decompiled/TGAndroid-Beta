package defpackage;
public final class oj9 implements Runnable {
    public final byte a;
    public final tj9 b;

    public oj9(tj9 tj9Var, byte b) {
        this.a = b;
        this.b = tj9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tj9 tj9Var = this.b;
        switch (b) {
            case 0:
                sm9 sm9Var = tj9Var.M2;
                if (sm9Var != null && tj9Var.g2 != null) {
                    tj9Var.N2 = true;
                    sm9Var.b().a.m(false);
                    try {
                        tj9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((dl9) tj9Var.g2).a(tj9Var, tj9Var.M2, true);
                    return;
                }
                return;
            case 1:
                tj9Var.K();
                return;
            default:
                tj9Var.P();
                return;
        }
    }
}

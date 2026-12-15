package defpackage;
public final class to9 implements Runnable {
    public final byte a;
    public final zo9 b;

    public to9(zo9 zo9Var, byte b) {
        this.a = b;
        this.b = zo9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zo9 zo9Var = this.b;
        switch (b) {
            case 0:
                yr9 yr9Var = zo9Var.M2;
                if (yr9Var != null && zo9Var.g2 != null) {
                    zo9Var.N2 = true;
                    yr9Var.b().a.n(false);
                    try {
                        zo9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((lq9) zo9Var.g2).a(zo9Var, zo9Var.M2, true);
                    return;
                }
                return;
            case 1:
                zo9Var.L();
                return;
            default:
                zo9Var.Q();
                return;
        }
    }
}

package defpackage;
public final class rp9 implements Runnable {
    public final byte a;
    public final wp9 b;

    public rp9(wp9 wp9Var, byte b) {
        this.a = b;
        this.b = wp9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wp9 wp9Var = this.b;
        switch (b) {
            case 0:
                ts9 ts9Var = wp9Var.P2;
                if (ts9Var != null && wp9Var.j2 != null) {
                    wp9Var.Q2 = true;
                    ts9Var.b().a.m(false);
                    try {
                        wp9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((gr9) wp9Var.j2).a(wp9Var, wp9Var.P2, true);
                    return;
                }
                return;
            case 1:
                wp9Var.L();
                return;
            default:
                wp9Var.Q();
                return;
        }
    }
}

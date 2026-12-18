package defpackage;
public final class sv9 implements Runnable {
    public final byte a;
    public final yv9 b;

    public sv9(yv9 yv9Var, byte b) {
        this.a = b;
        this.b = yv9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yv9 yv9Var = this.b;
        switch (b) {
            case 0:
                yy9 yy9Var = yv9Var.P2;
                if (yy9Var != null && yv9Var.j2 != null) {
                    yv9Var.Q2 = true;
                    yy9Var.b().a.m(false);
                    try {
                        yv9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((jx9) yv9Var.j2).a(yv9Var, yv9Var.P2, true);
                    return;
                }
                return;
            case 1:
                yv9Var.L();
                return;
            default:
                yv9Var.Q();
                return;
        }
    }
}

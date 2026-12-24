package defpackage;
public final class kx9 implements Runnable {
    public final byte a;
    public final px9 b;

    public kx9(px9 px9Var, byte b) {
        this.a = b;
        this.b = px9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        px9 px9Var = this.b;
        switch (b) {
            case 0:
                p0a p0aVar = px9Var.P2;
                if (p0aVar != null && px9Var.j2 != null) {
                    px9Var.Q2 = true;
                    p0aVar.b().a.m(false);
                    try {
                        px9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((bz9) px9Var.j2).a(px9Var, px9Var.P2, true);
                    return;
                }
                return;
            case 1:
                px9Var.L();
                return;
            default:
                px9Var.Q();
                return;
        }
    }
}

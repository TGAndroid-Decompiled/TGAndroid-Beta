package defpackage;
public final class v68 implements Runnable {
    public final byte a;
    public final g78 b;

    public v68(g78 g78Var, byte b) {
        this.a = b;
        this.b = g78Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g78 g78Var = this.b;
        switch (b) {
            case 0:
                if (g78Var.H) {
                    g78Var.b.invalidate();
                    return;
                }
                return;
            case 1:
                g78Var.h();
                return;
            default:
                int i = g78.r0;
                g78Var.h();
                return;
        }
    }
}

package defpackage;
public final class v78 implements Runnable {
    public final byte a;
    public final g88 b;

    public v78(g88 g88Var, byte b) {
        this.a = b;
        this.b = g88Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g88 g88Var = this.b;
        switch (b) {
            case 0:
                if (g88Var.H) {
                    g88Var.b.invalidate();
                    return;
                }
                return;
            case 1:
                g88Var.h();
                return;
            default:
                int i = g88.r0;
                g88Var.h();
                return;
        }
    }
}

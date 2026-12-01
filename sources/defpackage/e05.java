package defpackage;
public final class e05 implements Runnable {
    public final byte a;
    public final g05 b;
    public final boolean c;

    public e05(g05 g05Var, boolean z, byte b) {
        this.a = b;
        this.b = g05Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        g05 g05Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    g05Var.H.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    g05Var.w.setVisibility(8);
                    return;
                }
                return;
        }
    }
}

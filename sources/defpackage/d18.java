package defpackage;
public final class d18 implements Runnable {
    public final byte a;
    public final g18 b;

    public d18(g18 g18Var, byte b) {
        this.a = b;
        this.b = g18Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g18 g18Var = this.b;
        switch (b) {
            case 0:
                g18Var.k0();
                return;
            default:
                g18Var.j0();
                return;
        }
    }
}

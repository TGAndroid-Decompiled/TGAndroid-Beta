package defpackage;
public final class dp1 implements Runnable {
    public final byte a;
    public final g16 b;

    public dp1(g16 g16Var, byte b) {
        this.a = b;
        this.b = g16Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g16 g16Var = this.b;
        switch (b) {
            case 0:
                g16Var.s();
                return;
            case 1:
                g16Var.s();
                return;
            case 2:
                g16Var.I0 = false;
                Runnable runnable = g16Var.p;
                if (runnable != null) {
                    g16Var.p = null;
                    runnable.run();
                    return;
                }
                return;
            case 3:
                g16Var.s();
                return;
            case 4:
                z06 z06Var = g16Var.m;
                if (z06Var != null) {
                    nm.x1(z06Var.getContentView());
                    return;
                }
                return;
            case 5:
                z06 z06Var2 = g16Var.m;
                if (z06Var2 != null) {
                    nm.x1(z06Var2.getContentView());
                    return;
                }
                return;
            case 6:
                z06 z06Var3 = g16Var.m;
                if (z06Var3 != null) {
                    nm.x1(z06Var3.getContentView());
                    return;
                }
                return;
            case 7:
                g16Var.s();
                return;
            case 8:
                g16Var.s();
                return;
            default:
                g16Var.v();
                return;
        }
    }
}

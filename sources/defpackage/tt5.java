package defpackage;
public final class tt5 implements Runnable {
    public final byte a;
    public final wt5 b;

    public tt5(wt5 wt5Var, byte b) {
        this.a = b;
        this.b = wt5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wt5 wt5Var = this.b;
        switch (b) {
            case 0:
                u11 u11Var = wt5Var.A;
                if (u11Var != null) {
                    wt5Var.a.g(u11Var);
                    wt5Var.A = null;
                    return;
                }
                return;
            default:
                wt5Var.a(null, true, null);
                return;
        }
    }
}

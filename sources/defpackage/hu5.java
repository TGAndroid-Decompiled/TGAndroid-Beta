package defpackage;
public final class hu5 implements Runnable {
    public final byte a;
    public final ku5 b;

    public hu5(ku5 ku5Var, byte b) {
        this.a = b;
        this.b = ku5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ku5 ku5Var = this.b;
        switch (b) {
            case 0:
                z11 z11Var = ku5Var.A;
                if (z11Var != null) {
                    ku5Var.a.g(z11Var);
                    ku5Var.A = null;
                    return;
                }
                return;
            default:
                ku5Var.a(null, true, null);
                return;
        }
    }
}

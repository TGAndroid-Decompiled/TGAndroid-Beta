package defpackage;
public final class st5 implements Runnable {
    public final byte a;
    public final vt5 b;

    public st5(vt5 vt5Var, byte b) {
        this.a = b;
        this.b = vt5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vt5 vt5Var = this.b;
        switch (b) {
            case 0:
                t11 t11Var = vt5Var.A;
                if (t11Var != null) {
                    vt5Var.a.g(t11Var);
                    vt5Var.A = null;
                    return;
                }
                return;
            default:
                vt5Var.a(null, true, null);
                return;
        }
    }
}

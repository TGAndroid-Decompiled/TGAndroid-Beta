package defpackage;
public final class tr5 implements Runnable {
    public final byte a;
    public final wr5 b;

    public tr5(wr5 wr5Var, byte b) {
        this.a = b;
        this.b = wr5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wr5 wr5Var = this.b;
        switch (b) {
            case 0:
                v11 v11Var = wr5Var.A;
                if (v11Var != null) {
                    wr5Var.a.g(v11Var);
                    wr5Var.A = null;
                    return;
                }
                return;
            default:
                wr5Var.a(null, true, null);
                return;
        }
    }
}

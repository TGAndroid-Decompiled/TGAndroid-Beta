package defpackage;
public final class gt5 implements Runnable {
    public final byte a;
    public final jt5 b;

    public gt5(jt5 jt5Var, byte b) {
        this.a = b;
        this.b = jt5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jt5 jt5Var = this.b;
        switch (b) {
            case 0:
                c21 c21Var = jt5Var.A;
                if (c21Var != null) {
                    jt5Var.a.g(c21Var);
                    jt5Var.A = null;
                    return;
                }
                return;
            default:
                jt5Var.a(null, true, null);
                return;
        }
    }
}

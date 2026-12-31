package defpackage;
public final class oe6 implements pe6 {
    public final qe6 a;
    public final se6 b;

    public oe6(qe6 qe6Var, se6 se6Var) {
        this.a = qe6Var;
        this.b = se6Var;
    }

    @Override
    public final void a(String str) {
        qe6 qe6Var = this.a;
        if (str == null) {
            qe6Var.n = true;
            if (qe6Var.r) {
                pm.r(qe6Var);
            }
            qe6Var.r = false;
            this.b.b(null);
            return;
        }
        qe6Var.a(str, true);
    }

    @Override
    public final void b(String str) {
        this.a.a(str, false);
    }
}

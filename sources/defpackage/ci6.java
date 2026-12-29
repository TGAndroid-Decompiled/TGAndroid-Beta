package defpackage;
public final class ci6 implements di6 {
    public final ei6 a;
    public final gi6 b;

    public ci6(ei6 ei6Var, gi6 gi6Var) {
        this.a = ei6Var;
        this.b = gi6Var;
    }

    @Override
    public final void a(String str) {
        ei6 ei6Var = this.a;
        if (str == null) {
            ei6Var.n = true;
            if (ei6Var.r) {
                nm.r(ei6Var);
            }
            ei6Var.r = false;
            this.b.b(null);
            return;
        }
        ei6Var.a(str, true);
    }

    @Override
    public final void b(String str) {
        this.a.a(str, false);
    }
}

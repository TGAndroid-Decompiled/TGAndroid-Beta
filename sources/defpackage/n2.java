package defpackage;
public final class n2 implements Runnable {
    public final u2 a;
    public final v96 b;

    public n2(u2 u2Var, v96 v96Var) {
        this.a = u2Var;
        this.b = v96Var;
    }

    @Override
    public final void run() {
        if (this.a.a == this) {
            if (u2.f.b(this.a, this, u2.i(this.b))) {
                u2.f(this.a, false);
            }
        }
    }
}

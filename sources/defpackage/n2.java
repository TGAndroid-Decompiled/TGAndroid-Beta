package defpackage;
public final class n2 implements Runnable {
    public final u2 a;
    public final wb6 b;

    public n2(u2 u2Var, wb6 wb6Var) {
        this.a = u2Var;
        this.b = wb6Var;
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

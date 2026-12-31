package defpackage;
public final class i2 implements Runnable {
    public final o2 a;
    public final ib6 b;

    public i2(o2 o2Var, ib6 ib6Var) {
        this.a = o2Var;
        this.b = ib6Var;
    }

    @Override
    public final void run() {
        if (this.a.a == this) {
            Object k = o2.k(this.b);
            if (u2.h.b(this.a, this, k)) {
                o2.h(this.a, false);
            }
        }
    }
}

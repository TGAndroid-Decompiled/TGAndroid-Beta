package defpackage;
public final class gd2 extends hn {
    public final qd2 p;

    public gd2(qd2 qd2Var) {
        this.p = qd2Var;
    }

    @Override
    public final void invalidateSelf() {
        this.p.invalidate();
    }
}

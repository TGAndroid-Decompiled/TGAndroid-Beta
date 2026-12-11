package defpackage;
public final class jd2 extends nn {
    public final td2 p;

    public jd2(td2 td2Var) {
        this.p = td2Var;
    }

    @Override
    public final void invalidateSelf() {
        this.p.invalidate();
    }
}

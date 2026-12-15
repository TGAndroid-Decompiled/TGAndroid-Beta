package defpackage;
public final class jzc extends m35 {
    public final li2 E;

    public jzc(li2 li2Var, li2 li2Var2) {
        super(li2Var, 1.0f);
        this.E = li2Var2;
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.E.invalidate();
    }
}

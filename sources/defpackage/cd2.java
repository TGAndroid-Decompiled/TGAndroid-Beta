package defpackage;
public final class cd2 extends cn {
    public final md2 p;

    public cd2(md2 md2Var) {
        this.p = md2Var;
    }

    @Override
    public final void invalidateSelf() {
        this.p.invalidate();
    }
}

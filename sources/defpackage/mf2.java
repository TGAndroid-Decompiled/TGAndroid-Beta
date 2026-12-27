package defpackage;
public final class mf2 extends oo {
    public final wf2 p;

    public mf2(wf2 wf2Var) {
        this.p = wf2Var;
    }

    @Override
    public final void invalidateSelf() {
        this.p.invalidate();
    }
}

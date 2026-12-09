package defpackage;
public final class jq0 extends a87 {
    public final mq0 p;

    public jq0(mq0 mq0Var) {
        this.p = mq0Var;
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.p.invalidate();
    }
}

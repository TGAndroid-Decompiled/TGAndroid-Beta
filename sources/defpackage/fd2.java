package defpackage;
public final class fd2 extends ao {
    public final pd2 x;

    public fd2(pd2 pd2Var) {
        this.x = pd2Var;
    }

    @Override
    public final void invalidateSelf() {
        this.x.invalidate();
    }
}

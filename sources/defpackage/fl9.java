package defpackage;
public final class fl9 extends qz5 {
    public final wb1 e;

    public fl9(wb1 wb1Var) {
        this.e = wb1Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        this.e.resumeWith(vgc.a);
    }
}

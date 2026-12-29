package defpackage;
public final class jo9 extends m26 {
    public final mc1 e;

    public jo9(mc1 mc1Var) {
        this.e = mc1Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        this.e.resumeWith(a8f.a);
    }
}

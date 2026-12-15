package defpackage;
public final class jn9 extends v16 {
    public final jc1 e;

    public jn9(jc1 jc1Var) {
        this.e = jc1Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        this.e.resumeWith(mjc.a);
    }
}

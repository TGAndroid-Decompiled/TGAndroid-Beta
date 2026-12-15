package defpackage;
public final class gn9 extends t16 {
    public final jc1 e;

    public gn9(jc1 jc1Var) {
        this.e = jc1Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        this.e.resumeWith(fjc.a);
    }
}

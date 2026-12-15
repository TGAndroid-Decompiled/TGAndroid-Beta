package defpackage;
public final class kn9 extends w16 {
    public final jc1 e;

    public kn9(jc1 jc1Var) {
        this.e = jc1Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        this.e.resumeWith(ojc.a);
    }
}

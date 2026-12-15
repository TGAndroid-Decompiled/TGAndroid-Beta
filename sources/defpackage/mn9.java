package defpackage;
public final class mn9 extends y16 {
    public final jc1 e;

    public mn9(jc1 jc1Var) {
        this.e = jc1Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        this.e.resumeWith(qjc.a);
    }
}

package defpackage;
public final class qm9 extends l26 {
    public final lc1 e;

    public qm9(lc1 lc1Var) {
        this.e = lc1Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        this.e.resumeWith(j4f.a);
    }
}

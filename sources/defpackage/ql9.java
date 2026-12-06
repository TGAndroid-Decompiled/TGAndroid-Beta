package defpackage;
public final class ql9 extends vz5 {
    public final bc1 e;

    public ql9(bc1 bc1Var) {
        this.e = bc1Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        this.e.resumeWith(chc.a);
    }
}

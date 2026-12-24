package defpackage;
public final class p86 extends l86 {
    public final v86 e;

    public p86(v86 v86Var) {
        this.e = v86Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        this.e.v();
        throw null;
    }
}

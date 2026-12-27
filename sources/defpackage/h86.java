package defpackage;
public final class h86 extends d86 {
    public final n86 e;

    public h86(n86 n86Var) {
        this.e = n86Var;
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

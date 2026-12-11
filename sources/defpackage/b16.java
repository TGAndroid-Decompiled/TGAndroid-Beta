package defpackage;
public final class b16 extends x06 {
    public final h16 e;

    public b16(h16 h16Var) {
        this.e = h16Var;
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

package defpackage;
public final class m86 extends i86 {
    public final s86 e;

    public m86(s86 s86Var) {
        this.e = s86Var;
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

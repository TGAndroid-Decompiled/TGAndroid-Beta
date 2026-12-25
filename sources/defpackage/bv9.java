package defpackage;
public final class bv9 extends i86 {
    public final xd1 e;

    public bv9(xd1 xd1Var) {
        this.e = xd1Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        this.e.resumeWith(etc.a);
    }
}

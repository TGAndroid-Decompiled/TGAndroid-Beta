package defpackage;
public final class ku9 extends d76 {
    public final ad1 e;

    public ku9(ad1 ad1Var) {
        this.e = ad1Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        this.e.resumeWith(fsc.a);
    }
}

package defpackage;
public final class cm9 extends x06 {
    public final gc1 e;

    public cm9(gc1 gc1Var) {
        this.e = gc1Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        this.e.resumeWith(mhc.a);
    }
}

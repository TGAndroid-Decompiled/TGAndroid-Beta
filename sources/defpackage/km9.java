package defpackage;
public final class km9 extends z06 {
    public final gc1 e;

    public km9(gc1 gc1Var) {
        this.e = gc1Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        this.e.resumeWith(whc.a);
    }
}

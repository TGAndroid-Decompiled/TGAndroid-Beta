package defpackage;
public final class ip9 extends j26 {
    public final gc1 e;

    public ip9(gc1 gc1Var) {
        this.e = gc1Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        this.e.resumeWith(emc.a);
    }
}

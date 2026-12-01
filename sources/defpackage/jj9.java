package defpackage;
public final class jj9 extends ly5 {
    public final jb1 e;

    public jj9(jb1 jb1Var) {
        this.e = jb1Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        this.e.resumeWith(jec.a);
    }
}

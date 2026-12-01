package defpackage;
public final class gj9 extends ky5 {
    public final jb1 e;

    public gj9(jb1 jb1Var) {
        this.e = jb1Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        this.e.resumeWith(gec.a);
    }
}

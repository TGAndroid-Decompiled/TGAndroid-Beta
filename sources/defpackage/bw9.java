package defpackage;
public final class bw9 extends l86 {
    public final zd1 e;

    public bw9(zd1 zd1Var) {
        this.e = zd1Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        this.e.resumeWith(nuc.a);
    }
}

package defpackage;
public final class fs3 extends w16 {
    public final es3 e;

    public fs3(es3 es3Var) {
        this.e = es3Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        this.e.dispose();
    }
}

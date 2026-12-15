package defpackage;
public final class es3 extends v16 {
    public final ds3 e;

    public es3(ds3 ds3Var) {
        this.e = ds3Var;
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

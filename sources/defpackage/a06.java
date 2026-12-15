package defpackage;
public final class a06 extends w16 {
    public final tv4 e;

    public a06(tv4 tv4Var) {
        this.e = tv4Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        this.e.invoke(th);
    }
}

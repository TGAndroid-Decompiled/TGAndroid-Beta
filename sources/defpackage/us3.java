package defpackage;
public final class us3 extends l26 {
    public final ts3 e;

    public us3(ts3 ts3Var) {
        this.e = ts3Var;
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

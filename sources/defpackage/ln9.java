package defpackage;
public final class ln9 extends y16 {
    public final z16 e;

    public ln9(z16 z16Var) {
        this.e = z16Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof js2;
        z16 z16Var = this.e;
        if (z) {
            z16Var.resumeWith(e9f.a(((js2) v).a));
        } else {
            z16Var.resumeWith(iqd.a(v));
        }
    }
}

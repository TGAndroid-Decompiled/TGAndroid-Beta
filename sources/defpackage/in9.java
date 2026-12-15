package defpackage;
public final class in9 extends v16 {
    public final w16 e;

    public in9(w16 w16Var) {
        this.e = w16Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof js2;
        w16 w16Var = this.e;
        if (z) {
            w16Var.resumeWith(a9f.a(((js2) v).a));
        } else {
            w16Var.resumeWith(eqd.a(v));
        }
    }
}

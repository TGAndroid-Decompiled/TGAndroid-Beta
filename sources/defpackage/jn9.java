package defpackage;
public final class jn9 extends w16 {
    public final x16 e;

    public jn9(x16 x16Var) {
        this.e = x16Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof js2;
        x16 x16Var = this.e;
        if (z) {
            x16Var.resumeWith(c9f.a(((js2) v).a));
        } else {
            x16Var.resumeWith(gqd.a(v));
        }
    }
}

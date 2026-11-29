package defpackage;
public final class hh9 extends ex5 {
    public final fx5 e;

    public hh9(fx5 fx5Var) {
        this.e = fx5Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof er2;
        fx5 fx5Var = this.e;
        if (z) {
            fx5Var.resumeWith(w0f.a(((er2) v).a));
        } else {
            fx5Var.resumeWith(mid.a(v));
        }
    }
}

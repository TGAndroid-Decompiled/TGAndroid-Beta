package defpackage;
public final class bm9 extends x06 {
    public final y06 e;

    public bm9(y06 y06Var) {
        this.e = y06Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof xr2;
        y06 y06Var = this.e;
        if (z) {
            y06Var.resumeWith(w6f.a(((xr2) v).a));
        } else {
            y06Var.resumeWith(cod.a(v));
        }
    }
}

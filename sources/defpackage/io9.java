package defpackage;
public final class io9 extends m26 {
    public final n26 e;

    public io9(n26 n26Var) {
        this.e = n26Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof vr2;
        n26 n26Var = this.e;
        if (z) {
            n26Var.resumeWith(wzh.a(((vr2) v).a));
        } else {
            n26Var.resumeWith(ogg.a(v));
        }
    }
}

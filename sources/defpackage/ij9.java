package defpackage;
public final class ij9 extends ky5 {
    public final ly5 e;

    public ij9(ly5 ly5Var) {
        this.e = ly5Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof br2;
        ly5 ly5Var = this.e;
        if (z) {
            ly5Var.resumeWith(m3f.a(((br2) v).a));
        } else {
            ly5Var.resumeWith(wkd.a(v));
        }
    }
}

package defpackage;
public final class el9 extends qz5 {
    public final rz5 e;

    public el9(rz5 rz5Var) {
        this.e = rz5Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof pr2;
        rz5 rz5Var = this.e;
        if (z) {
            rz5Var.resumeWith(e6f.a(((pr2) v).a));
        } else {
            rz5Var.resumeWith(lnd.a(v));
        }
    }
}

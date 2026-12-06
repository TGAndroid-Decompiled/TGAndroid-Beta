package defpackage;
public final class pl9 extends vz5 {
    public final wz5 e;

    public pl9(wz5 wz5Var) {
        this.e = wz5Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof tr2;
        wz5 wz5Var = this.e;
        if (z) {
            wz5Var.resumeWith(i6f.a(((tr2) v).a));
        } else {
            wz5Var.resumeWith(qnd.a(v));
        }
    }
}

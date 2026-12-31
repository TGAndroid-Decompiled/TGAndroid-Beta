package defpackage;
public final class vi9 extends bz5 {
    public final cz5 e;

    public vi9(cz5 cz5Var) {
        this.e = cz5Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof fq2;
        cz5 cz5Var = this.e;
        if (z) {
            cz5Var.resumeWith(x7i.a(((fq2) v).a));
        } else {
            cz5Var.resumeWith(hog.a(v));
        }
    }
}

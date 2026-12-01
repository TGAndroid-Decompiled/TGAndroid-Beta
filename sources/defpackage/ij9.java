package defpackage;
public final class ij9 extends ly5 {
    public final my5 e;

    public ij9(my5 my5Var) {
        this.e = my5Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof br2;
        my5 my5Var = this.e;
        if (z) {
            my5Var.resumeWith(l3f.a(((br2) v).a));
        } else {
            my5Var.resumeWith(vkd.a(v));
        }
    }
}

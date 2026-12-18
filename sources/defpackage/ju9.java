package defpackage;
public final class ju9 extends d76 {
    public final e76 e;

    public ju9(e76 e76Var) {
        this.e = e76Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof ot2;
        e76 e76Var = this.e;
        if (z) {
            e76Var.resumeWith(wjf.a(((ot2) v).a));
        } else {
            e76Var.resumeWith(q0e.a(v));
        }
    }
}

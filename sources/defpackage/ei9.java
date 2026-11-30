package defpackage;
public final class ei9 extends mx5 {
    public final nx5 e;

    public ei9(nx5 nx5Var) {
        this.e = nx5Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof iq2;
        nx5 nx5Var = this.e;
        if (z) {
            nx5Var.resumeWith(e2f.a(((iq2) v).a));
        } else {
            nx5Var.resumeWith(sjd.a(v));
        }
    }
}

package defpackage;
public final class jm9 extends z06 {
    public final a16 e;

    public jm9(a16 a16Var) {
        this.e = a16Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof yr2;
        a16 a16Var = this.e;
        if (z) {
            a16Var.resumeWith(f7f.a(((yr2) v).a));
        } else {
            a16Var.resumeWith(jod.a(v));
        }
    }
}

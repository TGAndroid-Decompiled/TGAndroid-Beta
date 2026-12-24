package defpackage;
public final class aw9 extends l86 {
    public final m86 e;

    public aw9(m86 m86Var) {
        this.e = m86Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof ru2;
        m86 m86Var = this.e;
        if (z) {
            m86Var.resumeWith(jmf.a(((ru2) v).a));
        } else {
            m86Var.resumeWith(e3e.a(v));
        }
    }
}

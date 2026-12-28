package defpackage;
public final class pm9 extends l26 {
    public final m26 e;

    public pm9(m26 m26Var) {
        this.e = m26Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof ur2;
        m26 m26Var = this.e;
        if (z) {
            m26Var.resumeWith(gwh.a(((ur2) v).a));
        } else {
            m26Var.resumeWith(ycg.a(v));
        }
    }
}

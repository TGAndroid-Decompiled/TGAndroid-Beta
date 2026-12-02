package defpackage;
public final class eh0 implements dh0 {
    public final oqa a;

    public eh0(oqa oqaVar) {
        this.a = oqaVar;
    }

    @Override
    public final void a(ru2 ru2Var) {
        boolean c = ru2Var.c();
        oqa oqaVar = this.a;
        if (c) {
            oqaVar.j(null, oqaVar.E);
            return;
        }
        v59 v59Var = oqaVar.u;
        if (v59Var != null) {
            ((v35) v59Var.b).onConnectionFailed(ru2Var);
        }
    }
}

package defpackage;
public final class fh0 implements eh0 {
    public final oqa a;

    public fh0(oqa oqaVar) {
        this.a = oqaVar;
    }

    @Override
    public final void a(su2 su2Var) {
        boolean c = su2Var.c();
        oqa oqaVar = this.a;
        if (c) {
            oqaVar.j(null, oqaVar.E);
            return;
        }
        v59 v59Var = oqaVar.u;
        if (v59Var != null) {
            ((w35) v59Var.b).onConnectionFailed(su2Var);
        }
    }
}

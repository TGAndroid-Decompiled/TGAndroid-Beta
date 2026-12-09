package defpackage;
public final class ph0 implements oh0 {
    public final dta a;

    public ph0(dta dtaVar) {
        this.a = dtaVar;
    }

    @Override
    public final void a(bv2 bv2Var) {
        boolean c = bv2Var.c();
        dta dtaVar = this.a;
        if (c) {
            dtaVar.j(null, dtaVar.E);
            return;
        }
        n19 n19Var = dtaVar.u;
        if (n19Var != null) {
            ((o55) n19Var.b).onConnectionFailed(bv2Var);
        }
    }
}

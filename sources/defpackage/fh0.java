package defpackage;
public final class fh0 implements eh0 {
    public final ura a;

    public fh0(ura uraVar) {
        this.a = uraVar;
    }

    @Override
    public final void a(su2 su2Var) {
        boolean c = su2Var.c();
        ura uraVar = this.a;
        if (c) {
            uraVar.j(null, uraVar.E);
            return;
        }
        ct8 ct8Var = uraVar.u;
        if (ct8Var != null) {
            ((e45) ct8Var.b).onConnectionFailed(su2Var);
        }
    }
}

package defpackage;
public final class gi0 implements fi0 {
    public final gua a;

    public gi0(gua guaVar) {
        this.a = guaVar;
    }

    @Override
    public final void a(wu2 wu2Var) {
        boolean d = wu2Var.d();
        gua guaVar = this.a;
        if (d) {
            guaVar.j(null, guaVar.E);
            return;
        }
        q8b q8bVar = guaVar.u;
        if (q8bVar != null) {
            ((y75) q8bVar.b).onConnectionFailed(wu2Var);
        }
    }
}

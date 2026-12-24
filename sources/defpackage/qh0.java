package defpackage;
public final class qh0 implements ph0 {
    public final cwa a;

    public qh0(cwa cwaVar) {
        this.a = cwaVar;
    }

    @Override
    public final void a(kv2 kv2Var) {
        boolean d = kv2Var.d();
        cwa cwaVar = this.a;
        if (d) {
            cwaVar.j(null, cwaVar.E);
            return;
        }
        rdd rddVar = cwaVar.u;
        if (rddVar != null) {
            ((r65) rddVar.b).onConnectionFailed(kv2Var);
        }
    }
}

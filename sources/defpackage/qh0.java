package defpackage;
public final class qh0 implements ph0 {
    public final jua a;

    public qh0(jua juaVar) {
        this.a = juaVar;
    }

    @Override
    public final void a(mv2 mv2Var) {
        boolean c = mv2Var.c();
        jua juaVar = this.a;
        if (c) {
            juaVar.j(null, juaVar.E);
            return;
        }
        jv8 jv8Var = juaVar.u;
        if (jv8Var != null) {
            ((h65) jv8Var.b).onConnectionFailed(mv2Var);
        }
    }
}

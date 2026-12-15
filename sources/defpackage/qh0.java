package defpackage;
public final class qh0 implements ph0 {
    public final iua a;

    public qh0(iua iuaVar) {
        this.a = iuaVar;
    }

    @Override
    public final void a(mv2 mv2Var) {
        boolean c = mv2Var.c();
        iua iuaVar = this.a;
        if (c) {
            iuaVar.j(null, iuaVar.E);
            return;
        }
        iv8 iv8Var = iuaVar.u;
        if (iv8Var != null) {
            ((g65) iv8Var.b).onConnectionFailed(mv2Var);
        }
    }
}

package defpackage;
public final class qh0 implements ph0 {
    public final wsa a;

    public qh0(wsa wsaVar) {
        this.a = wsaVar;
    }

    @Override
    public final void a(av2 av2Var) {
        boolean c = av2Var.c();
        wsa wsaVar = this.a;
        if (c) {
            wsaVar.j(null, wsaVar.E);
            return;
        }
        fu8 fu8Var = wsaVar.u;
        if (fu8Var != null) {
            ((o55) fu8Var.b).onConnectionFailed(av2Var);
        }
    }
}

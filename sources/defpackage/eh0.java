package defpackage;
public final class eh0 implements dh0 {
    public final nqa a;

    public eh0(nqa nqaVar) {
        this.a = nqaVar;
    }

    @Override
    public final void a(ru2 ru2Var) {
        boolean c = ru2Var.c();
        nqa nqaVar = this.a;
        if (c) {
            nqaVar.j(null, nqaVar.E);
            return;
        }
        u59 u59Var = nqaVar.u;
        if (u59Var != null) {
            ((u35) u59Var.b).onConnectionFailed(ru2Var);
        }
    }
}

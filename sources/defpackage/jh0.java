package defpackage;
public final class jh0 implements ih0 {
    public final hsa a;

    public jh0(hsa hsaVar) {
        this.a = hsaVar;
    }

    @Override
    public final void a(wu2 wu2Var) {
        boolean c = wu2Var.c();
        hsa hsaVar = this.a;
        if (c) {
            hsaVar.j(null, hsaVar.E);
            return;
        }
        he9 he9Var = hsaVar.u;
        if (he9Var != null) {
            ((k45) he9Var.b).onConnectionFailed(wu2Var);
        }
    }
}

package defpackage;
public final class n7d extends d6 {
    public final p7d a;

    public n7d(p7d p7dVar) {
        this.a = p7dVar;
    }

    @Override
    public final void b(int i) {
        p7d p7dVar = this.a;
        e97 e97Var = p7dVar.n;
        if (i == -1) {
            p7dVar.finishFragment();
        } else if (i == 1) {
            if (e97Var != null) {
                e97Var.k.with_my_score = false;
                p7dVar.showDialog(fla.B0(p7dVar.getParentActivity(), e97Var, null, false, p7dVar.h));
            }
        } else if (i == 2) {
            p7d.a0(p7dVar.d, e97Var, p7dVar.getParentActivity(), p7dVar.r, p7dVar.e);
        }
    }
}

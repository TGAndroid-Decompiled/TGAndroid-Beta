package defpackage;
public final class u7d extends d6 {
    public final w7d a;

    public u7d(w7d w7dVar) {
        this.a = w7dVar;
    }

    @Override
    public final void b(int i) {
        w7d w7dVar = this.a;
        k97 k97Var = w7dVar.n;
        if (i == -1) {
            w7dVar.finishFragment();
        } else if (i == 1) {
            if (k97Var != null) {
                k97Var.k.with_my_score = false;
                w7dVar.showDialog(qla.B0(w7dVar.getParentActivity(), k97Var, null, false, w7dVar.h));
            }
        } else if (i == 2) {
            w7d.a0(w7dVar.d, k97Var, w7dVar.getParentActivity(), w7dVar.r, w7dVar.e);
        }
    }
}

package defpackage;
public final class o2d extends d6 {
    public final q2d a;

    public o2d(q2d q2dVar) {
        this.a = q2dVar;
    }

    @Override
    public final void b(int i) {
        q2d q2dVar = this.a;
        s67 s67Var = q2dVar.n;
        if (i == -1) {
            q2dVar.finishFragment();
        } else if (i == 1) {
            if (s67Var != null) {
                s67Var.k.with_my_score = false;
                q2dVar.showDialog(dha.H0(q2dVar.getParentActivity(), s67Var, null, false, q2dVar.h));
            }
        } else if (i == 2) {
            q2d.a0(q2dVar.d, s67Var, q2dVar.getParentActivity(), q2dVar.r, q2dVar.e);
        }
    }
}

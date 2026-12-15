package defpackage;
public final class lad extends d6 {
    public final nad a;

    public lad(nad nadVar) {
        this.a = nadVar;
    }

    @Override
    public final void b(int i) {
        nad nadVar = this.a;
        bb7 bb7Var = nadVar.n;
        if (i == -1) {
            nadVar.finishFragment();
        } else if (i == 1) {
            if (bb7Var != null) {
                bb7Var.k.with_my_score = false;
                nadVar.showDialog(una.B0(nadVar.getParentActivity(), bb7Var, null, false, nadVar.h));
            }
        } else if (i == 2) {
            nad.b0(nadVar.d, bb7Var, nadVar.getParentActivity(), nadVar.r, nadVar.e);
        }
    }
}

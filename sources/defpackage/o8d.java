package defpackage;
public final class o8d extends d6 {
    public final q8d a;

    public o8d(q8d q8dVar) {
        this.a = q8dVar;
    }

    @Override
    public final void b(int i) {
        q8d q8dVar = this.a;
        pa7 pa7Var = q8dVar.n;
        if (i == -1) {
            q8dVar.finishFragment();
        } else if (i == 1) {
            if (pa7Var != null) {
                pa7Var.k.with_my_score = false;
                q8dVar.showDialog(nma.B0(q8dVar.getParentActivity(), pa7Var, null, false, q8dVar.h));
            }
        } else if (i == 2) {
            q8d.a0(q8dVar.d, pa7Var, q8dVar.getParentActivity(), q8dVar.r, q8dVar.e);
        }
    }
}

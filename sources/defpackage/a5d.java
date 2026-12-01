package defpackage;
public final class a5d extends d6 {
    public final c5d a;

    public a5d(c5d c5dVar) {
        this.a = c5dVar;
    }

    @Override
    public final void b(int i) {
        c5d c5dVar = this.a;
        z77 z77Var = c5dVar.n;
        if (i == -1) {
            c5dVar.finishFragment();
        } else if (i == 1) {
            if (z77Var != null) {
                z77Var.k.with_my_score = false;
                c5dVar.showDialog(jja.B0(c5dVar.getParentActivity(), z77Var, null, false, c5dVar.h));
            }
        } else if (i == 2) {
            c5d.a0(c5dVar.d, z77Var, c5dVar.getParentActivity(), c5dVar.r, c5dVar.e);
        }
    }
}

package defpackage;
public final class v4d extends d6 {
    public final x4d a;

    public v4d(x4d x4dVar) {
        this.a = x4dVar;
    }

    @Override
    public final void b(int i) {
        x4d x4dVar = this.a;
        z77 z77Var = x4dVar.n;
        if (i == -1) {
            x4dVar.finishFragment();
        } else if (i == 1) {
            if (z77Var != null) {
                z77Var.k.with_my_score = false;
                x4dVar.showDialog(fja.B0(x4dVar.getParentActivity(), z77Var, null, false, x4dVar.h));
            }
        } else if (i == 2) {
            x4d.Z(x4dVar.d, z77Var, x4dVar.getParentActivity(), x4dVar.r, x4dVar.e);
        }
    }
}

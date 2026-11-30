package defpackage;
public final class v3d extends d6 {
    public final x3d a;

    public v3d(x3d x3dVar) {
        this.a = x3dVar;
    }

    @Override
    public final void b(int i) {
        x3d x3dVar = this.a;
        a77 a77Var = x3dVar.n;
        if (i == -1) {
            x3dVar.finishFragment();
        } else if (i == 1) {
            if (a77Var != null) {
                a77Var.k.with_my_score = false;
                x3dVar.showDialog(dia.H0(x3dVar.getParentActivity(), a77Var, null, false, x3dVar.h));
            }
        } else if (i == 2) {
            x3d.Z(x3dVar.d, a77Var, x3dVar.getParentActivity(), x3dVar.r, x3dVar.e);
        }
    }
}

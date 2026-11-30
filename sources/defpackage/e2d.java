package defpackage;
public final class e2d extends d6 {
    public final g2d a;

    public e2d(g2d g2dVar) {
        this.a = g2dVar;
    }

    @Override
    public final void b(int i) {
        g2d g2dVar = this.a;
        y57 y57Var = g2dVar.n;
        if (i == -1) {
            g2dVar.finishFragment();
        } else if (i == 1) {
            if (y57Var != null) {
                y57Var.k.with_my_score = false;
                g2dVar.showDialog(xga.H0(g2dVar.getParentActivity(), y57Var, null, false, g2dVar.h));
            }
        } else if (i == 2) {
            g2d.Y(g2dVar.d, y57Var, g2dVar.getParentActivity(), g2dVar.r, g2dVar.e);
        }
    }
}

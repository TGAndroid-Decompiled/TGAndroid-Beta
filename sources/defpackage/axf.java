package defpackage;
public final class axf extends c6 {
    public final cxf a;

    public axf(cxf cxfVar) {
        this.a = cxfVar;
    }

    @Override
    public final void b(int i) {
        cxf cxfVar = this.a;
        xa7 xa7Var = cxfVar.n;
        if (i == -1) {
            cxfVar.finishFragment();
        } else if (i == 1) {
            if (xa7Var != null) {
                xa7Var.k.with_my_score = false;
                cxfVar.showDialog(rma.C0(cxfVar.getParentActivity(), xa7Var, null, false, cxfVar.h));
            }
        } else if (i == 2) {
            cxf.i0(cxfVar.d, xa7Var, cxfVar.getParentActivity(), cxfVar.r, cxfVar.e);
        }
    }
}

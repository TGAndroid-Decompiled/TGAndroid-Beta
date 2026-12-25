package defpackage;
public final class bmd extends d6 {
    public final dmd a;

    public bmd(dmd dmdVar) {
        this.a = dmdVar;
    }

    @Override
    public final void b(int i) {
        dmd dmdVar = this.a;
        qh7 qh7Var = dmdVar.n;
        if (i == -1) {
            dmdVar.finishFragment();
        } else if (i == 1) {
            if (qh7Var != null) {
                qh7Var.k.with_my_score = false;
                dmdVar.showDialog(jwa.C0(dmdVar.getParentActivity(), qh7Var, null, false, dmdVar.h));
            }
        } else if (i == 2) {
            dmd.h0(dmdVar.d, qh7Var, dmdVar.getParentActivity(), dmdVar.r, dmdVar.e);
        }
    }
}

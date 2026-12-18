package defpackage;
public final class ukd extends d6 {
    public final wkd a;

    public ukd(wkd wkdVar) {
        this.a = wkdVar;
    }

    @Override
    public final void b(int i) {
        wkd wkdVar = this.a;
        ug7 ug7Var = wkdVar.n;
        if (i == -1) {
            wkdVar.finishFragment();
        } else if (i == 1) {
            if (ug7Var != null) {
                ug7Var.k.with_my_score = false;
                wkdVar.showDialog(tva.B0(wkdVar.getParentActivity(), ug7Var, null, false, wkdVar.h));
            }
        } else if (i == 2) {
            wkd.h0(wkdVar.d, ug7Var, wkdVar.getParentActivity(), wkdVar.r, wkdVar.e);
        }
    }
}

package defpackage;
public final class tdd extends d6 {
    public final vdd a;

    public tdd(vdd vddVar) {
        this.a = vddVar;
    }

    @Override
    public final void b(int i) {
        vdd vddVar = this.a;
        fc7 fc7Var = vddVar.n;
        if (i == -1) {
            vddVar.finishFragment();
        } else if (i == 1) {
            if (fc7Var != null) {
                fc7Var.k.with_my_score = false;
                vddVar.showDialog(tpa.C0(vddVar.getParentActivity(), fc7Var, null, false, vddVar.h));
            }
        } else if (i == 2) {
            vdd.a0(vddVar.d, fc7Var, vddVar.getParentActivity(), vddVar.r, vddVar.e);
        }
    }
}

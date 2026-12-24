package defpackage;
public final class jnd extends d6 {
    public final lnd a;

    public jnd(lnd lndVar) {
        this.a = lndVar;
    }

    @Override
    public final void b(int i) {
        lnd lndVar = this.a;
        fi7 fi7Var = lndVar.n;
        if (i == -1) {
            lndVar.finishFragment();
        } else if (i == 1) {
            if (fi7Var != null) {
                fi7Var.k.with_my_score = false;
                lndVar.showDialog(jxa.C0(lndVar.getParentActivity(), fi7Var, null, false, lndVar.h));
            }
        } else if (i == 2) {
            lnd.h0(lndVar.d, fi7Var, lndVar.getParentActivity(), lndVar.r, lndVar.e);
        }
    }
}

package defpackage;
public final class jad extends d6 {
    public final lad a;

    public jad(lad ladVar) {
        this.a = ladVar;
    }

    @Override
    public final void b(int i) {
        lad ladVar = this.a;
        ab7 ab7Var = ladVar.n;
        if (i == -1) {
            ladVar.finishFragment();
        } else if (i == 1) {
            if (ab7Var != null) {
                ab7Var.k.with_my_score = false;
                ladVar.showDialog(tna.B0(ladVar.getParentActivity(), ab7Var, null, false, ladVar.h));
            }
        } else if (i == 2) {
            lad.b0(ladVar.d, ab7Var, ladVar.getParentActivity(), ladVar.r, ladVar.e);
        }
    }
}

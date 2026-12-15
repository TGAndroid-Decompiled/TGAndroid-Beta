package defpackage;
public final class nad extends d6 {
    public final pad a;

    public nad(pad padVar) {
        this.a = padVar;
    }

    @Override
    public final void b(int i) {
        pad padVar = this.a;
        db7 db7Var = padVar.n;
        if (i == -1) {
            padVar.finishFragment();
        } else if (i == 1) {
            if (db7Var != null) {
                db7Var.k.with_my_score = false;
                padVar.showDialog(wna.B0(padVar.getParentActivity(), db7Var, null, false, padVar.h));
            }
        } else if (i == 2) {
            pad.b0(padVar.d, db7Var, padVar.getParentActivity(), padVar.r, padVar.e);
        }
    }
}

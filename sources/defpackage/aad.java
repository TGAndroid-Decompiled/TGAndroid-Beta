package defpackage;
public final class aad extends d6 {
    public final cad a;

    public aad(cad cadVar) {
        this.a = cadVar;
    }

    @Override
    public final void b(int i) {
        cad cadVar = this.a;
        xa7 xa7Var = cadVar.n;
        if (i == -1) {
            cadVar.finishFragment();
        } else if (i == 1) {
            if (xa7Var != null) {
                xa7Var.k.with_my_score = false;
                cadVar.showDialog(qna.B0(cadVar.getParentActivity(), xa7Var, null, false, cadVar.h));
            }
        } else if (i == 2) {
            cad.b0(cadVar.d, xa7Var, cadVar.getParentActivity(), cadVar.r, cadVar.e);
        }
    }
}

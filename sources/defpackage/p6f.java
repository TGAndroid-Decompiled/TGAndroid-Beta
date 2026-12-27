package defpackage;
public final class p6f extends d6 {
    public final r6f a;

    public p6f(r6f r6fVar) {
        this.a = r6fVar;
    }

    @Override
    public final void b(int i) {
        r6f r6fVar = this.a;
        vh7 vh7Var = r6fVar.n;
        if (i == -1) {
            r6fVar.finishFragment();
        } else if (i == 1) {
            if (vh7Var != null) {
                vh7Var.k.with_my_score = false;
                r6fVar.showDialog(bxa.C0(r6fVar.getParentActivity(), vh7Var, null, false, r6fVar.h));
            }
        } else if (i == 2) {
            r6f.i0(r6fVar.d, vh7Var, r6fVar.getParentActivity(), r6fVar.r, r6fVar.e);
        }
    }
}

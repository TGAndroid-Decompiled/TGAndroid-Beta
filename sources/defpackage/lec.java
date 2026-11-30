package defpackage;
public final class lec implements vx2 {
    public final lec a;
    public final a93 b;

    public lec(lec lecVar, a93 a93Var) {
        this.a = lecVar;
        this.b = a93Var;
    }

    public final void a(a93 a93Var) {
        if (this.b != a93Var) {
            lec lecVar = this.a;
            if (lecVar != null) {
                lecVar.a(a93Var);
                return;
            }
            return;
        }
        llb.g("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
    }

    @Override
    public final Object fold(Object obj, kt4 kt4Var) {
        return kt4Var.invoke(obj, this);
    }

    @Override
    public final vx2 get(wx2 wx2Var) {
        return cie.a(this, wx2Var);
    }

    @Override
    public final wx2 getKey() {
        return cj7.d;
    }

    @Override
    public final xx2 minusKey(wx2 wx2Var) {
        return cie.b(this, wx2Var);
    }

    @Override
    public final xx2 plus(xx2 xx2Var) {
        return cie.c(this, xx2Var);
    }
}

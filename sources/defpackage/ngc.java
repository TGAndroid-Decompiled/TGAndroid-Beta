package defpackage;
public final class ngc implements iz2 {
    public final ngc a;
    public final oa3 b;

    public ngc(ngc ngcVar, oa3 oa3Var) {
        this.a = ngcVar;
        this.b = oa3Var;
    }

    public final void a(oa3 oa3Var) {
        if (this.b != oa3Var) {
            ngc ngcVar = this.a;
            if (ngcVar != null) {
                ngcVar.a(oa3Var);
                return;
            }
            return;
        }
        knb.g("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
    }

    @Override
    public final Object fold(Object obj, bv4 bv4Var) {
        return bv4Var.invoke(obj, this);
    }

    @Override
    public final iz2 get(jz2 jz2Var) {
        return jke.a(this, jz2Var);
    }

    @Override
    public final jz2 getKey() {
        return xk7.d;
    }

    @Override
    public final kz2 minusKey(jz2 jz2Var) {
        return jke.b(this, jz2Var);
    }

    @Override
    public final kz2 plus(kz2 kz2Var) {
        return jke.c(this, kz2Var);
    }
}

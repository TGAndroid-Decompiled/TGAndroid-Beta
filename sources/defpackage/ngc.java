package defpackage;
public final class ngc implements hz2 {
    public final ngc a;
    public final na3 b;

    public ngc(ngc ngcVar, na3 na3Var) {
        this.a = ngcVar;
        this.b = na3Var;
    }

    public final void a(na3 na3Var) {
        if (this.b != na3Var) {
            ngc ngcVar = this.a;
            if (ngcVar != null) {
                ngcVar.a(na3Var);
                return;
            }
            return;
        }
        knb.g("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
    }

    @Override
    public final Object fold(Object obj, av4 av4Var) {
        return av4Var.invoke(obj, this);
    }

    @Override
    public final hz2 get(iz2 iz2Var) {
        return kke.a(this, iz2Var);
    }

    @Override
    public final iz2 getKey() {
        return xk7.d;
    }

    @Override
    public final jz2 minusKey(iz2 iz2Var) {
        return kke.b(this, iz2Var);
    }

    @Override
    public final jz2 plus(jz2 jz2Var) {
        return kke.c(this, jz2Var);
    }
}

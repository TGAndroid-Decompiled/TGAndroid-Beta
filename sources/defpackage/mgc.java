package defpackage;
public final class mgc implements hz2 {
    public final mgc a;
    public final na3 b;

    public mgc(mgc mgcVar, na3 na3Var) {
        this.a = mgcVar;
        this.b = na3Var;
    }

    public final void a(na3 na3Var) {
        if (this.b != na3Var) {
            mgc mgcVar = this.a;
            if (mgcVar != null) {
                mgcVar.a(na3Var);
                return;
            }
            return;
        }
        jnb.g("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
    }

    @Override
    public final Object fold(Object obj, zu4 zu4Var) {
        return zu4Var.invoke(obj, this);
    }

    @Override
    public final hz2 get(iz2 iz2Var) {
        return jke.a(this, iz2Var);
    }

    @Override
    public final iz2 getKey() {
        return wk7.d;
    }

    @Override
    public final jz2 minusKey(iz2 iz2Var) {
        return jke.b(this, iz2Var);
    }

    @Override
    public final jz2 plus(jz2 jz2Var) {
        return jke.c(this, jz2Var);
    }
}

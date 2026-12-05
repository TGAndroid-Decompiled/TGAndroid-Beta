package defpackage;
public final class cic implements hz2 {
    public final cic a;
    public final na3 b;

    public cic(cic cicVar, na3 na3Var) {
        this.a = cicVar;
        this.b = na3Var;
    }

    public final void a(na3 na3Var) {
        if (this.b != na3Var) {
            cic cicVar = this.a;
            if (cicVar != null) {
                cicVar.a(na3Var);
                return;
            }
            return;
        }
        xob.c("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
    }

    @Override
    public final Object fold(Object obj, jv4 jv4Var) {
        return jv4Var.invoke(obj, this);
    }

    @Override
    public final hz2 get(iz2 iz2Var) {
        return yle.a(this, iz2Var);
    }

    @Override
    public final iz2 getKey() {
        return il7.d;
    }

    @Override
    public final jz2 minusKey(iz2 iz2Var) {
        return yle.b(this, iz2Var);
    }

    @Override
    public final jz2 plus(jz2 jz2Var) {
        return yle.c(this, jz2Var);
    }
}

package defpackage;
public final class skc implements b03 {
    public final skc a;
    public final jb3 b;

    public skc(skc skcVar, jb3 jb3Var) {
        this.a = skcVar;
        this.b = jb3Var;
    }

    public final void a(jb3 jb3Var) {
        if (this.b != jb3Var) {
            skc skcVar = this.a;
            if (skcVar != null) {
                skcVar.a(jb3Var);
                return;
            }
            return;
        }
        prb.b("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
    }

    @Override
    public final Object fold(Object obj, gw4 gw4Var) {
        return gw4Var.invoke(obj, this);
    }

    @Override
    public final b03 get(c03 c03Var) {
        return xoe.a(this, c03Var);
    }

    @Override
    public final c03 getKey() {
        return hn7.d;
    }

    @Override
    public final d03 minusKey(c03 c03Var) {
        return xoe.b(this, c03Var);
    }

    @Override
    public final d03 plus(d03 d03Var) {
        return xoe.c(this, d03Var);
    }
}

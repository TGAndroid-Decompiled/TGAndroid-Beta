package defpackage;
public final class ukc implements b03 {
    public final ukc a;
    public final jb3 b;

    public ukc(ukc ukcVar, jb3 jb3Var) {
        this.a = ukcVar;
        this.b = jb3Var;
    }

    public final void a(jb3 jb3Var) {
        if (this.b != jb3Var) {
            ukc ukcVar = this.a;
            if (ukcVar != null) {
                ukcVar.a(jb3Var);
                return;
            }
            return;
        }
        trb.b("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
    }

    @Override
    public final Object fold(Object obj, hw4 hw4Var) {
        return hw4Var.invoke(obj, this);
    }

    @Override
    public final b03 get(c03 c03Var) {
        return zoe.a(this, c03Var);
    }

    @Override
    public final c03 getKey() {
        return in7.d;
    }

    @Override
    public final d03 minusKey(c03 c03Var) {
        return zoe.b(this, c03Var);
    }

    @Override
    public final d03 plus(d03 d03Var) {
        return zoe.c(this, d03Var);
    }
}

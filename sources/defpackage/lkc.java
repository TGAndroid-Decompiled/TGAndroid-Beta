package defpackage;
public final class lkc implements b03 {
    public final lkc a;
    public final jb3 b;

    public lkc(lkc lkcVar, jb3 jb3Var) {
        this.a = lkcVar;
        this.b = jb3Var;
    }

    public final void a(jb3 jb3Var) {
        if (this.b != jb3Var) {
            lkc lkcVar = this.a;
            if (lkcVar != null) {
                lkcVar.a(jb3Var);
                return;
            }
            return;
        }
        irb.b("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
    }

    @Override
    public final Object fold(Object obj, ew4 ew4Var) {
        return ew4Var.invoke(obj, this);
    }

    @Override
    public final b03 get(c03 c03Var) {
        return noe.a(this, c03Var);
    }

    @Override
    public final c03 getKey() {
        return en7.d;
    }

    @Override
    public final d03 minusKey(c03 c03Var) {
        return noe.b(this, c03Var);
    }

    @Override
    public final d03 plus(d03 d03Var) {
        return noe.c(this, d03Var);
    }
}

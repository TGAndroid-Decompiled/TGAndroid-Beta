package defpackage;
public final class bfe implements a23 {
    public final bfe a;
    public final ld3 b;

    public bfe(bfe bfeVar, ld3 ld3Var) {
        this.a = bfeVar;
        this.b = ld3Var;
    }

    public final void a(ld3 ld3Var) {
        if (this.b != ld3Var) {
            bfe bfeVar = this.a;
            if (bfeVar != null) {
                bfeVar.a(ld3Var);
                return;
            }
            return;
        }
        dld.b("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
    }

    @Override
    public final Object fold(Object obj, k15 k15Var) {
        return k15Var.invoke(obj, this);
    }

    @Override
    public final a23 get(b23 b23Var) {
        return fmg.a(this, b23Var);
    }

    @Override
    public final b23 getKey() {
        return bbh.e;
    }

    @Override
    public final c23 minusKey(b23 b23Var) {
        return fmg.b(this, b23Var);
    }

    @Override
    public final c23 plus(c23 c23Var) {
        return fmg.c(this, c23Var);
    }
}

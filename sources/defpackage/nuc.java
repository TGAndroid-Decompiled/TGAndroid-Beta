package defpackage;
public final class nuc implements g23 {
    public final nuc a;
    public final rd3 b;

    public nuc(nuc nucVar, rd3 rd3Var) {
        this.a = nucVar;
        this.b = rd3Var;
    }

    public final void a(rd3 rd3Var) {
        if (this.b != rd3Var) {
            nuc nucVar = this.a;
            if (nucVar != null) {
                nucVar.a(rd3Var);
                return;
            }
            return;
        }
        qac.g("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
    }

    @Override
    public final Object fold(Object obj, o15 o15Var) {
        return o15Var.invoke(obj, this);
    }

    @Override
    public final g23 get(h23 h23Var) {
        return q1f.a(this, h23Var);
    }

    @Override
    public final h23 getKey() {
        return mqf.e;
    }

    @Override
    public final i23 minusKey(h23 h23Var) {
        return q1f.b(this, h23Var);
    }

    @Override
    public final i23 plus(i23 i23Var) {
        return q1f.c(this, i23Var);
    }
}

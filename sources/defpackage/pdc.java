package defpackage;
public final class pdc implements qy2 {
    public final pdc a;
    public final w93 b;

    public pdc(pdc pdcVar, w93 w93Var) {
        this.a = pdcVar;
        this.b = w93Var;
    }

    public final void a(w93 w93Var) {
        if (this.b != w93Var) {
            pdc pdcVar = this.a;
            if (pdcVar != null) {
                pdcVar.a(w93Var);
                return;
            }
            return;
        }
        okb.g("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
    }

    @Override
    public final Object fold(Object obj, kt4 kt4Var) {
        return kt4Var.invoke(obj, this);
    }

    @Override
    public final qy2 get(ry2 ry2Var) {
        return r7e.a(this, ry2Var);
    }

    @Override
    public final ry2 getKey() {
        return vi7.d;
    }

    @Override
    public final sy2 minusKey(ry2 ry2Var) {
        return r7e.b(this, ry2Var);
    }

    @Override
    public final sy2 plus(sy2 sy2Var) {
        return r7e.c(this, sy2Var);
    }
}

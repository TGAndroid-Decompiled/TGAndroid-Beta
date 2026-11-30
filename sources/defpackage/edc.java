package defpackage;
public final class edc implements tx2 {
    public final edc a;
    public final x83 b;

    public edc(edc edcVar, x83 x83Var) {
        this.a = edcVar;
        this.b = x83Var;
    }

    public final void a(x83 x83Var) {
        if (this.b != x83Var) {
            edc edcVar = this.a;
            if (edcVar != null) {
                edcVar.a(x83Var);
                return;
            }
            return;
        }
        wtb.i("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
    }

    @Override
    public final Object fold(Object obj, ft4 ft4Var) {
        return ft4Var.invoke(obj, this);
    }

    @Override
    public final tx2 get(ux2 ux2Var) {
        return x1e.a(this, ux2Var);
    }

    @Override
    public final ux2 getKey() {
        return zh7.d;
    }

    @Override
    public final vx2 minusKey(ux2 ux2Var) {
        return x1e.b(this, ux2Var);
    }

    @Override
    public final vx2 plus(vx2 vx2Var) {
        return x1e.c(this, vx2Var);
    }
}

package defpackage;
public final class nhf implements sx2 {
    public final nhf a;
    public final a93 b;

    public nhf(nhf nhfVar, a93 a93Var) {
        this.a = nhfVar;
        this.b = a93Var;
    }

    public final void a(a93 a93Var) {
        if (this.b != a93Var) {
            nhf nhfVar = this.a;
            if (nhfVar != null) {
                nhfVar.a(a93Var);
                return;
            }
            return;
        }
        une.b("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
    }

    @Override
    public final Object fold(Object obj, vu4 vu4Var) {
        return vu4Var.invoke(obj, this);
    }

    @Override
    public final sx2 get(tx2 tx2Var) {
        return rqh.a(this, tx2Var);
    }

    @Override
    public final tx2 getKey() {
        return qci.e;
    }

    @Override
    public final ux2 minusKey(tx2 tx2Var) {
        return rqh.b(this, tx2Var);
    }

    @Override
    public final ux2 plus(ux2 ux2Var) {
        return rqh.c(this, ux2Var);
    }
}

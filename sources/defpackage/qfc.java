package defpackage;
public final class qfc implements oy2 {
    public final qfc a;
    public final u93 b;

    public qfc(qfc qfcVar, u93 u93Var) {
        this.a = qfcVar;
        this.b = u93Var;
    }

    public final void a(u93 u93Var) {
        if (this.b != u93Var) {
            qfc qfcVar = this.a;
            if (qfcVar != null) {
                qfcVar.a(u93Var);
                return;
            }
            return;
        }
        qmb.g("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
    }

    @Override
    public final Object fold(Object obj, hu4 hu4Var) {
        return hu4Var.invoke(obj, this);
    }

    @Override
    public final oy2 get(py2 py2Var) {
        return kje.a(this, py2Var);
    }

    @Override
    public final py2 getKey() {
        return dk7.d;
    }

    @Override
    public final qy2 minusKey(py2 py2Var) {
        return kje.b(this, py2Var);
    }

    @Override
    public final qy2 plus(qy2 qy2Var) {
        return kje.c(this, qy2Var);
    }
}

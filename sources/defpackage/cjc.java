package defpackage;
public final class cjc implements rz2 {
    public final cjc a;
    public final xa3 b;

    public cjc(cjc cjcVar, xa3 xa3Var) {
        this.a = cjcVar;
        this.b = xa3Var;
    }

    public final void a(xa3 xa3Var) {
        if (this.b != xa3Var) {
            cjc cjcVar = this.a;
            if (cjcVar != null) {
                cjcVar.a(xa3Var);
                return;
            }
            return;
        }
        bqb.d("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
    }

    @Override
    public final Object fold(Object obj, tv4 tv4Var) {
        return tv4Var.invoke(obj, this);
    }

    @Override
    public final rz2 get(sz2 sz2Var) {
        return xme.a(this, sz2Var);
    }

    @Override
    public final sz2 getKey() {
        return um7.d;
    }

    @Override
    public final tz2 minusKey(sz2 sz2Var) {
        return xme.b(this, sz2Var);
    }

    @Override
    public final tz2 plus(tz2 tz2Var) {
        return xme.c(this, tz2Var);
    }
}

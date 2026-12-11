package defpackage;
public final class sic implements oz2 {
    public final sic a;
    public final va3 b;

    public sic(sic sicVar, va3 va3Var) {
        this.a = sicVar;
        this.b = va3Var;
    }

    public final void a(va3 va3Var) {
        if (this.b != va3Var) {
            sic sicVar = this.a;
            if (sicVar != null) {
                sicVar.a(va3Var);
                return;
            }
            return;
        }
        xpb.d("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
    }

    @Override
    public final Object fold(Object obj, rv4 rv4Var) {
        return rv4Var.invoke(obj, this);
    }

    @Override
    public final oz2 get(pz2 pz2Var) {
        return pme.a(this, pz2Var);
    }

    @Override
    public final pz2 getKey() {
        return hm7.d;
    }

    @Override
    public final qz2 minusKey(pz2 pz2Var) {
        return pme.b(this, pz2Var);
    }

    @Override
    public final qz2 plus(qz2 qz2Var) {
        return pme.c(this, qz2Var);
    }
}

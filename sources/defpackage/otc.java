package defpackage;
public final class otc implements g13 {
    public final otc a;
    public final pc3 b;

    public otc(otc otcVar, pc3 pc3Var) {
        this.a = otcVar;
        this.b = pc3Var;
    }

    public final void a(pc3 pc3Var) {
        if (this.b != pc3Var) {
            otc otcVar = this.a;
            if (otcVar != null) {
                otcVar.a(pc3Var);
                return;
            }
            return;
        }
        wzb.b("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
    }

    @Override
    public final Object fold(Object obj, l05 l05Var) {
        return l05Var.invoke(obj, this);
    }

    @Override
    public final g13 get(h13 h13Var) {
        return f0f.a(this, h13Var);
    }

    @Override
    public final h13 getKey() {
        return ipf.e;
    }

    @Override
    public final i13 minusKey(h13 h13Var) {
        return f0f.b(this, h13Var);
    }

    @Override
    public final i13 plus(i13 i13Var) {
        return f0f.c(this, i13Var);
    }
}

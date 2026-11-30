package defpackage;
public final class et7 implements lz5 {
    public final lz5 a;
    public final ica b;

    public et7(lz5 lz5Var) {
        lz5Var.getClass();
        this.a = lz5Var;
        this.b = new ica(lz5Var.d());
    }

    @Override
    public final void b(c30 c30Var, Object obj) {
        if (obj != null) {
            c30Var.j(this.a, obj);
        } else {
            c30Var.g();
        }
    }

    @Override
    public final Object c(npf npfVar) {
        if (npfVar.i()) {
            return npfVar.l(this.a);
        }
        return null;
    }

    @Override
    public final hca d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && et7.class == obj.getClass() && xt5.a(this.a, ((et7) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

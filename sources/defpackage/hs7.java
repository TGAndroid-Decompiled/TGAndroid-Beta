package defpackage;
public final class hs7 implements dz5 {
    public final dz5 a;
    public final iba b;

    public hs7(dz5 dz5Var) {
        dz5Var.getClass();
        this.a = dz5Var;
        this.b = new iba(dz5Var.d());
    }

    @Override
    public final void b(c40 c40Var, Object obj) {
        if (obj != null) {
            c40Var.j(this.a, obj);
        } else {
            c40Var.g();
        }
    }

    @Override
    public final Object c(hof hofVar) {
        if (hofVar.i()) {
            return hofVar.l(this.a);
        }
        return null;
    }

    @Override
    public final hba d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && hs7.class == obj.getClass() && pt5.a(this.a, ((hs7) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

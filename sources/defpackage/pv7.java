package defpackage;
public final class pv7 implements t06 {
    public final t06 a;
    public final ica b;

    public pv7(t06 t06Var) {
        t06Var.getClass();
        this.a = t06Var;
        this.b = new ica(t06Var.d());
    }

    @Override
    public final void b(y40 y40Var, Object obj) {
        if (obj != null) {
            y40Var.j(this.a, obj);
        } else {
            y40Var.g();
        }
    }

    @Override
    public final Object c(nti ntiVar) {
        if (ntiVar.i()) {
            return ntiVar.l(this.a);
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
        if (obj != null && pv7.class == obj.getClass() && lv5.a(this.a, ((pv7) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

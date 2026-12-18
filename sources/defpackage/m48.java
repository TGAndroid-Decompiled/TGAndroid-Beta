package defpackage;
public final class m48 implements a96 {
    public final a96 a;
    public final ppa b;

    public m48(a96 a96Var) {
        a96Var.getClass();
        this.a = a96Var;
        this.b = new ppa(a96Var.d());
    }

    @Override
    public final void b(u40 u40Var, Object obj) {
        if (obj != null) {
            u40Var.j(this.a, obj);
        } else {
            u40Var.g();
        }
    }

    @Override
    public final Object c(i6g i6gVar) {
        if (i6gVar.i()) {
            return i6gVar.l(this.a);
        }
        return null;
    }

    @Override
    public final opa d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m48.class == obj.getClass() && j36.a(this.a, ((m48) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

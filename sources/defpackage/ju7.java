package defpackage;
public final class ju7 implements i06 {
    public final i06 a;
    public final nda b;

    public ju7(i06 i06Var) {
        i06Var.getClass();
        this.a = i06Var;
        this.b = new nda(i06Var.d());
    }

    @Override
    public final void b(m30 m30Var, Object obj) {
        if (obj != null) {
            m30Var.j(this.a, obj);
        } else {
            m30Var.g();
        }
    }

    @Override
    public final Object c(qqf qqfVar) {
        if (qqfVar.i()) {
            return qqfVar.l(this.a);
        }
        return null;
    }

    @Override
    public final mda d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ju7.class == obj.getClass() && uu5.a(this.a, ((ju7) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

package defpackage;
public final class iu7 implements j06 {
    public final j06 a;
    public final mda b;

    public iu7(j06 j06Var) {
        j06Var.getClass();
        this.a = j06Var;
        this.b = new mda(j06Var.d());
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
    public final Object c(pqf pqfVar) {
        if (pqfVar.i()) {
            return pqfVar.l(this.a);
        }
        return null;
    }

    @Override
    public final lda d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && iu7.class == obj.getClass() && vu5.a(this.a, ((iu7) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

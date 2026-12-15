package defpackage;
public final class ly7 implements w36 {
    public final w36 a;
    public final sha b;

    public ly7(w36 w36Var) {
        w36Var.getClass();
        this.a = w36Var;
        this.b = new sha(w36Var.d());
    }

    @Override
    public final void b(k40 k40Var, Object obj) {
        if (obj != null) {
            k40Var.j(this.a, obj);
        } else {
            k40Var.g();
        }
    }

    @Override
    public final Object c(cwf cwfVar) {
        if (cwfVar.i()) {
            return cwfVar.l(this.a);
        }
        return null;
    }

    @Override
    public final rha d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ly7.class == obj.getClass() && gy5.a(this.a, ((ly7) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

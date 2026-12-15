package defpackage;
public final class jy7 implements u36 {
    public final u36 a;
    public final qha b;

    public jy7(u36 u36Var) {
        u36Var.getClass();
        this.a = u36Var;
        this.b = new qha(u36Var.d());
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
    public final Object c(awf awfVar) {
        if (awfVar.i()) {
            return awfVar.l(this.a);
        }
        return null;
    }

    @Override
    public final pha d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && jy7.class == obj.getClass() && ey5.a(this.a, ((jy7) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

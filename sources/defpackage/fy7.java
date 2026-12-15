package defpackage;
public final class fy7 implements r36 {
    public final r36 a;
    public final mha b;

    public fy7(r36 r36Var) {
        r36Var.getClass();
        this.a = r36Var;
        this.b = new mha(r36Var.d());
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
    public final Object c(ovf ovfVar) {
        if (ovfVar.i()) {
            return ovfVar.l(this.a);
        }
        return null;
    }

    @Override
    public final lha d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fy7.class == obj.getClass() && by5.a(this.a, ((fy7) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

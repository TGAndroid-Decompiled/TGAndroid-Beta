package defpackage;
public final class jw7 implements n16 {
    public final n16 a;
    public final jfa b;

    public jw7(n16 n16Var) {
        n16Var.getClass();
        this.a = n16Var;
        this.b = new jfa(n16Var.d());
    }

    @Override
    public final void b(a40 a40Var, Object obj) {
        if (obj != null) {
            a40Var.j(this.a, obj);
        } else {
            a40Var.g();
        }
    }

    @Override
    public final Object c(etf etfVar) {
        if (etfVar.i()) {
            return etfVar.l(this.a);
        }
        return null;
    }

    @Override
    public final ifa d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && jw7.class == obj.getClass() && yv5.a(this.a, ((jw7) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

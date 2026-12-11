package defpackage;
public final class ix7 implements v26 {
    public final v26 a;
    public final hga b;

    public ix7(v26 v26Var) {
        v26Var.getClass();
        this.a = v26Var;
        this.b = new hga(v26Var.d());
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
    public final Object c(vtf vtfVar) {
        if (vtfVar.i()) {
            return vtfVar.l(this.a);
        }
        return null;
    }

    @Override
    public final gga d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ix7.class == obj.getClass() && fx5.a(this.a, ((ix7) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

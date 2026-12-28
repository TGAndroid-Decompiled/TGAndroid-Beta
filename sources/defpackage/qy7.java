package defpackage;
public final class qy7 implements d46 {
    public final d46 a;
    public final vga b;

    public qy7(d46 d46Var) {
        d46Var.getClass();
        this.a = d46Var;
        this.b = new vga(d46Var.d());
    }

    @Override
    public final void b(d50 d50Var, Object obj) {
        if (obj != null) {
            d50Var.j(this.a, obj);
        } else {
            d50Var.g();
        }
    }

    @Override
    public final Object c(iii iiiVar) {
        if (iiiVar.i()) {
            return iiiVar.l(this.a);
        }
        return null;
    }

    @Override
    public final uga d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && qy7.class == obj.getClass() && uy5.a(this.a, ((qy7) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

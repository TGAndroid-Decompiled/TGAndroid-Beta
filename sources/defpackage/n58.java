package defpackage;
public final class n58 implements fa6 {
    public final fa6 a;
    public final gqa b;

    public n58(fa6 fa6Var) {
        fa6Var.getClass();
        this.a = fa6Var;
        this.b = new gqa(fa6Var.d());
    }

    @Override
    public final void b(u50 u50Var, Object obj) {
        if (obj != null) {
            u50Var.j(this.a, obj);
        } else {
            u50Var.g();
        }
    }

    @Override
    public final Object c(l7g l7gVar) {
        if (l7gVar.i()) {
            return l7gVar.l(this.a);
        }
        return null;
    }

    @Override
    public final fqa d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n58.class == obj.getClass() && n46.a(this.a, ((n58) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

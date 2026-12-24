package defpackage;
public final class oz7 implements h46 {
    public final h46 a;
    public final oja b;

    public oz7(h46 h46Var) {
        h46Var.getClass();
        this.a = h46Var;
        this.b = new oja(h46Var.d());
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
    public final Object c(kzf kzfVar) {
        if (kzfVar.i()) {
            return kzfVar.l(this.a);
        }
        return null;
    }

    @Override
    public final nja d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && oz7.class == obj.getClass() && ry5.a(this.a, ((oz7) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

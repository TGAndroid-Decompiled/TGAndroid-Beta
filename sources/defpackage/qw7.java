package defpackage;
public final class qw7 implements s16 {
    public final s16 a;
    public final ufa b;

    public qw7(s16 s16Var) {
        s16Var.getClass();
        this.a = s16Var;
        this.b = new ufa(s16Var.d());
    }

    @Override
    public final void b(f40 f40Var, Object obj) {
        if (obj != null) {
            f40Var.j(this.a, obj);
        } else {
            f40Var.g();
        }
    }

    @Override
    public final Object c(ktf ktfVar) {
        if (ktfVar.i()) {
            return ktfVar.l(this.a);
        }
        return null;
    }

    @Override
    public final tfa d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && qw7.class == obj.getClass() && dw5.a(this.a, ((qw7) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

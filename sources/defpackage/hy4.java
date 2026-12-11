package defpackage;
public abstract class hy4 implements Cloneable {
    public final jy4 a;
    public jy4 b;

    public hy4(jy4 jy4Var) {
        this.a = jy4Var;
        if (!jy4Var.g()) {
            this.b = jy4Var.i();
        } else {
            ih6.i("Default instance must be immutable.");
            throw null;
        }
    }

    public final jy4 a() {
        jy4 b = b();
        b.getClass();
        if (jy4.f(b, true)) {
            return b;
        }
        throw new lhc();
    }

    public final jy4 b() {
        boolean g = this.b.g();
        jy4 jy4Var = this.b;
        if (!g) {
            return jy4Var;
        }
        jy4Var.getClass();
        o49 o49Var = o49.c;
        o49Var.getClass();
        o49Var.a(jy4Var.getClass()).c(jy4Var);
        jy4Var.h();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            jy4 i = this.a.i();
            jy4 jy4Var = this.b;
            o49 o49Var = o49.c;
            o49Var.getClass();
            o49Var.a(i.getClass()).b(i, jy4Var);
            this.b = i;
        }
    }

    public final Object clone() {
        hy4 hy4Var = (hy4) this.a.c(5);
        hy4Var.b = b();
        return hy4Var;
    }
}

package defpackage;
public abstract class a45 implements Cloneable {
    public final c45 a;
    public c45 b;

    public a45(c45 c45Var) {
        this.a = c45Var;
        if (!c45Var.g()) {
            this.b = c45Var.i();
        } else {
            po6.j("Default instance must be immutable.");
            throw null;
        }
    }

    public final c45 a() {
        c45 b = b();
        b.getClass();
        if (c45.f(b, true)) {
            return b;
        }
        throw new qde();
    }

    public final c45 b() {
        boolean g = this.b.g();
        c45 c45Var = this.b;
        if (!g) {
            return c45Var;
        }
        c45Var.getClass();
        ce9 ce9Var = ce9.c;
        ce9Var.getClass();
        ce9Var.a(c45Var.getClass()).c(c45Var);
        c45Var.h();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            c45 i = this.a.i();
            c45 c45Var = this.b;
            ce9 ce9Var = ce9.c;
            ce9Var.getClass();
            ce9Var.a(i.getClass()).b(i, c45Var);
            this.b = i;
        }
    }

    public final Object clone() {
        a45 a45Var = (a45) this.a.c(5);
        a45Var.b = b();
        return a45Var;
    }
}

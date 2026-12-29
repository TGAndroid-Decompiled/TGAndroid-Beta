package defpackage;
public abstract class a05 implements Cloneable {
    public final c05 a;
    public c05 b;

    public a05(c05 c05Var) {
        this.a = c05Var;
        if (!c05Var.g()) {
            this.b = c05Var.i();
        } else {
            ej6.j("Default instance must be immutable.");
            throw null;
        }
    }

    public final c05 a() {
        c05 b = b();
        b.getClass();
        if (c05.f(b, true)) {
            return b;
        }
        throw new z7f();
    }

    public final c05 b() {
        boolean g = this.b.g();
        c05 c05Var = this.b;
        if (!g) {
            return c05Var;
        }
        c05Var.getClass();
        x69 x69Var = x69.c;
        x69Var.getClass();
        x69Var.a(c05Var.getClass()).c(c05Var);
        c05Var.h();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            c05 i = this.a.i();
            c05 c05Var = this.b;
            x69 x69Var = x69.c;
            x69Var.getClass();
            x69Var.a(i.getClass()).b(i, c05Var);
            this.b = i;
        }
    }

    public final Object clone() {
        a05 a05Var = (a05) this.a.c(5);
        a05Var.b = b();
        return a05Var;
    }
}

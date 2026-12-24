package defpackage;
public abstract class f45 implements Cloneable {
    public final h45 a;
    public h45 b;

    public f45(h45 h45Var) {
        this.a = h45Var;
        if (!h45Var.g()) {
            this.b = h45Var.i();
        } else {
            wo6.j("Default instance must be immutable.");
            throw null;
        }
    }

    public final h45 a() {
        h45 b = b();
        b.getClass();
        if (h45.f(b, true)) {
            return b;
        }
        throw new muc();
    }

    public final h45 b() {
        boolean g = this.b.g();
        h45 h45Var = this.b;
        if (!g) {
            return h45Var;
        }
        h45Var.getClass();
        ge9 ge9Var = ge9.c;
        ge9Var.getClass();
        ge9Var.a(h45Var.getClass()).c(h45Var);
        h45Var.h();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            h45 i = this.a.i();
            h45 h45Var = this.b;
            ge9 ge9Var = ge9.c;
            ge9Var.getClass();
            ge9Var.a(i.getClass()).b(i, h45Var);
            this.b = i;
        }
    }

    public final Object clone() {
        f45 f45Var = (f45) this.a.c(5);
        f45Var.b = b();
        return f45Var;
    }
}

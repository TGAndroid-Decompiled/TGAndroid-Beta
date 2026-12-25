package defpackage;
public abstract class d45 implements Cloneable {
    public final f45 a;
    public f45 b;

    public d45(f45 f45Var) {
        this.a = f45Var;
        if (!f45Var.g()) {
            this.b = f45Var.i();
        } else {
            to6.k("Default instance must be immutable.");
            throw null;
        }
    }

    public final f45 a() {
        f45 b = b();
        b.getClass();
        if (f45.f(b, true)) {
            return b;
        }
        throw new dtc();
    }

    public final f45 b() {
        boolean g = this.b.g();
        f45 f45Var = this.b;
        if (!g) {
            return f45Var;
        }
        f45Var.getClass();
        gd9 gd9Var = gd9.c;
        gd9Var.getClass();
        gd9Var.a(f45Var.getClass()).c(f45Var);
        f45Var.h();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            f45 i = this.a.i();
            f45 f45Var = this.b;
            gd9 gd9Var = gd9.c;
            gd9Var.getClass();
            gd9Var.a(i.getClass()).b(i, f45Var);
            this.b = i;
        }
    }

    public final Object clone() {
        d45 d45Var = (d45) this.a.c(5);
        d45Var.b = b();
        return d45Var;
    }
}

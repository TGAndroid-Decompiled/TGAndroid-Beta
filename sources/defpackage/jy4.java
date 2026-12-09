package defpackage;
public abstract class jy4 implements Cloneable {
    public final ly4 a;
    public ly4 b;

    public jy4(ly4 ly4Var) {
        this.a = ly4Var;
        if (!ly4Var.g()) {
            this.b = ly4Var.i();
        } else {
            jh6.j("Default instance must be immutable.");
            throw null;
        }
    }

    public final ly4 a() {
        ly4 b = b();
        b.getClass();
        if (ly4.f(b, true)) {
            return b;
        }
        throw new vhc();
    }

    public final ly4 b() {
        boolean g = this.b.g();
        ly4 ly4Var = this.b;
        if (!g) {
            return ly4Var;
        }
        ly4Var.getClass();
        z49 z49Var = z49.c;
        z49Var.getClass();
        z49Var.a(ly4Var.getClass()).c(ly4Var);
        ly4Var.h();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            ly4 i = this.a.i();
            ly4 ly4Var = this.b;
            z49 z49Var = z49.c;
            z49Var.getClass();
            z49Var.a(i.getClass()).b(i, ly4Var);
            this.b = i;
        }
    }

    public final Object clone() {
        jy4 jy4Var = (jy4) this.a.c(5);
        jy4Var.b = b();
        return jy4Var;
    }
}

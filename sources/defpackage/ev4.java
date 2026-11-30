package defpackage;
public abstract class ev4 implements Cloneable {
    public final gv4 a;
    public gv4 b;

    public ev4(gv4 gv4Var) {
        this.a = gv4Var;
        if (!gv4Var.g()) {
            this.b = gv4Var.i();
        } else {
            kr5.i("Default instance must be immutable.");
            throw null;
        }
    }

    public final gv4 a() {
        gv4 b = b();
        b.getClass();
        if (gv4.f(b, true)) {
            return b;
        }
        throw new wbc();
    }

    public final gv4 b() {
        boolean g = this.b.g();
        gv4 gv4Var = this.b;
        if (!g) {
            return gv4Var;
        }
        gv4Var.getClass();
        uy8 uy8Var = uy8.c;
        uy8Var.getClass();
        uy8Var.a(gv4Var.getClass()).c(gv4Var);
        gv4Var.h();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            gv4 i = this.a.i();
            gv4 gv4Var = this.b;
            uy8 uy8Var = uy8.c;
            uy8Var.getClass();
            uy8Var.a(i.getClass()).b(i, gv4Var);
            this.b = i;
        }
    }

    public final Object clone() {
        ev4 ev4Var = (ev4) this.a.c(5);
        ev4Var.b = b();
        return ev4Var;
    }
}

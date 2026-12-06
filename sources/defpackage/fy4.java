package defpackage;
public abstract class fy4 implements Cloneable {
    public final hy4 a;
    public hy4 b;

    public fy4(hy4 hy4Var) {
        this.a = hy4Var;
        if (!hy4Var.g()) {
            this.b = hy4Var.i();
        } else {
            eg6.i("Default instance must be immutable.");
            throw null;
        }
    }

    public final hy4 a() {
        hy4 b = b();
        b.getClass();
        if (hy4.f(b, true)) {
            return b;
        }
        throw new bhc();
    }

    public final hy4 b() {
        boolean g = this.b.g();
        hy4 hy4Var = this.b;
        if (!g) {
            return hy4Var;
        }
        hy4Var.getClass();
        o39 o39Var = o39.c;
        o39Var.getClass();
        o39Var.a(hy4Var.getClass()).c(hy4Var);
        hy4Var.h();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            hy4 i = this.a.i();
            hy4 hy4Var = this.b;
            o39 o39Var = o39.c;
            o39Var.getClass();
            o39Var.a(i.getClass()).b(i, hy4Var);
            this.b = i;
        }
    }

    public final Object clone() {
        fy4 fy4Var = (fy4) this.a.c(5);
        fy4Var.b = b();
        return fy4Var;
    }
}

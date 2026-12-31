package defpackage;
public abstract class kx4 implements Cloneable {
    public final mx4 a;
    public mx4 b;

    public kx4(mx4 mx4Var) {
        this.a = mx4Var;
        if (!mx4Var.g()) {
            this.b = mx4Var.i();
        } else {
            qf6.j("Default instance must be immutable.");
            throw null;
        }
    }

    public final mx4 a() {
        mx4 b = b();
        b.getClass();
        if (mx4.f(b, true)) {
            return b;
        }
        throw new egf();
    }

    public final mx4 b() {
        boolean g = this.b.g();
        mx4 mx4Var = this.b;
        if (!g) {
            return mx4Var;
        }
        mx4Var.getClass();
        q19 q19Var = q19.c;
        q19Var.getClass();
        q19Var.a(mx4Var.getClass()).c(mx4Var);
        mx4Var.h();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            mx4 i = this.a.i();
            mx4 mx4Var = this.b;
            q19 q19Var = q19.c;
            q19Var.getClass();
            q19Var.a(i.getClass()).b(i, mx4Var);
            this.b = i;
        }
    }

    public final Object clone() {
        kx4 kx4Var = (kx4) this.a.c(5);
        kx4Var.b = b();
        return kx4Var;
    }
}

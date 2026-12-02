package defpackage;
public abstract class qx4 implements Cloneable {
    public final sx4 a;
    public sx4 b;

    public qx4(sx4 sx4Var) {
        this.a = sx4Var;
        if (!sx4Var.g()) {
            this.b = sx4Var.i();
        } else {
            of6.i("Default instance must be immutable.");
            throw null;
        }
    }

    public final sx4 a() {
        sx4 b = b();
        b.getClass();
        if (sx4.f(b, true)) {
            return b;
        }
        throw new ffc();
    }

    public final sx4 b() {
        boolean g = this.b.g();
        sx4 sx4Var = this.b;
        if (!g) {
            return sx4Var;
        }
        sx4Var.getClass();
        y19 y19Var = y19.c;
        y19Var.getClass();
        y19Var.a(sx4Var.getClass()).c(sx4Var);
        sx4Var.h();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            sx4 i = this.a.i();
            sx4 sx4Var = this.b;
            y19 y19Var = y19.c;
            y19Var.getClass();
            y19Var.a(i.getClass()).b(i, sx4Var);
            this.b = i;
        }
    }

    public final Object clone() {
        qx4 qx4Var = (qx4) this.a.c(5);
        qx4Var.b = b();
        return qx4Var;
    }
}

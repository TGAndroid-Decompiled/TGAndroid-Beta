package defpackage;
public abstract class rx4 implements Cloneable {
    public final tx4 a;
    public tx4 b;

    public rx4(tx4 tx4Var) {
        this.a = tx4Var;
        if (!tx4Var.g()) {
            this.b = tx4Var.i();
        } else {
            pf6.i("Default instance must be immutable.");
            throw null;
        }
    }

    public final tx4 a() {
        tx4 b = b();
        b.getClass();
        if (tx4.f(b, true)) {
            return b;
        }
        throw new ffc();
    }

    public final tx4 b() {
        boolean g = this.b.g();
        tx4 tx4Var = this.b;
        if (!g) {
            return tx4Var;
        }
        tx4Var.getClass();
        y19 y19Var = y19.c;
        y19Var.getClass();
        y19Var.a(tx4Var.getClass()).c(tx4Var);
        tx4Var.h();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            tx4 i = this.a.i();
            tx4 tx4Var = this.b;
            y19 y19Var = y19.c;
            y19Var.getClass();
            y19Var.a(i.getClass()).b(i, tx4Var);
            this.b = i;
        }
    }

    public final Object clone() {
        rx4 rx4Var = (rx4) this.a.c(5);
        rx4Var.b = b();
        return rx4Var;
    }
}

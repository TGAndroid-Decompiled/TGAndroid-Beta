package defpackage;
public abstract class px4 implements Cloneable {
    public final rx4 a;
    public rx4 b;

    public px4(rx4 rx4Var) {
        this.a = rx4Var;
        if (!rx4Var.g()) {
            this.b = rx4Var.i();
        } else {
            nf6.i("Default instance must be immutable.");
            throw null;
        }
    }

    public final rx4 a() {
        rx4 b = b();
        b.getClass();
        if (rx4.f(b, true)) {
            return b;
        }
        throw new efc();
    }

    public final rx4 b() {
        boolean g = this.b.g();
        rx4 rx4Var = this.b;
        if (!g) {
            return rx4Var;
        }
        rx4Var.getClass();
        x19 x19Var = x19.c;
        x19Var.getClass();
        x19Var.a(rx4Var.getClass()).c(rx4Var);
        rx4Var.h();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            rx4 i = this.a.i();
            rx4 rx4Var = this.b;
            x19 x19Var = x19.c;
            x19Var.getClass();
            x19Var.a(i.getClass()).b(i, rx4Var);
            this.b = i;
        }
    }

    public final Object clone() {
        px4 px4Var = (px4) this.a.c(5);
        px4Var.b = b();
        return px4Var;
    }
}

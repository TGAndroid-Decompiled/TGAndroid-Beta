package defpackage;
public abstract class ez4 implements Cloneable {
    public final gz4 a;
    public gz4 b;

    public ez4(gz4 gz4Var) {
        this.a = gz4Var;
        if (!gz4Var.g()) {
            this.b = gz4Var.i();
        } else {
            vi6.i("Default instance must be immutable.");
            throw null;
        }
    }

    public final gz4 a() {
        gz4 b = b();
        b.getClass();
        if (gz4.f(b, true)) {
            return b;
        }
        throw new dmc();
    }

    public final gz4 b() {
        boolean g = this.b.g();
        gz4 gz4Var = this.b;
        if (!g) {
            return gz4Var;
        }
        gz4Var.getClass();
        q79 q79Var = q79.c;
        q79Var.getClass();
        q79Var.a(gz4Var.getClass()).c(gz4Var);
        gz4Var.h();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            gz4 i = this.a.i();
            gz4 gz4Var = this.b;
            q79 q79Var = q79.c;
            q79Var.getClass();
            q79Var.a(i.getClass()).b(i, gz4Var);
            this.b = i;
        }
    }

    public final Object clone() {
        ez4 ez4Var = (ez4) this.a.c(5);
        ez4Var.b = b();
        return ez4Var;
    }
}

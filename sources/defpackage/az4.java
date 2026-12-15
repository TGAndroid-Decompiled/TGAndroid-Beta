package defpackage;
public abstract class az4 implements Cloneable {
    public final cz4 a;
    public cz4 b;

    public az4(cz4 cz4Var) {
        this.a = cz4Var;
        if (!cz4Var.g()) {
            this.b = cz4Var.i();
        } else {
            ji6.j("Default instance must be immutable.");
            throw null;
        }
    }

    public final cz4 a() {
        cz4 b = b();
        b.getClass();
        if (cz4.f(b, true)) {
            return b;
        }
        throw new pjc();
    }

    public final cz4 b() {
        boolean g = this.b.g();
        cz4 cz4Var = this.b;
        if (!g) {
            return cz4Var;
        }
        cz4Var.getClass();
        w59 w59Var = w59.c;
        w59Var.getClass();
        w59Var.a(cz4Var.getClass()).c(cz4Var);
        cz4Var.h();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            cz4 i = this.a.i();
            cz4 cz4Var = this.b;
            w59 w59Var = w59.c;
            w59Var.getClass();
            w59Var.a(i.getClass()).b(i, cz4Var);
            this.b = i;
        }
    }

    public final Object clone() {
        az4 az4Var = (az4) this.a.c(5);
        az4Var.b = b();
        return az4Var;
    }
}

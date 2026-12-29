package defpackage;
public abstract class r3g {
    public final b4g a;
    public ex5[] b;

    public r3g() {
        this(new b4g());
    }

    public final void a() {
        ex5[] ex5VarArr = this.b;
        if (ex5VarArr != null) {
            ex5 ex5Var = ex5VarArr[0];
            ex5 ex5Var2 = ex5VarArr[1];
            b4g b4gVar = this.a;
            if (ex5Var2 == null) {
                ex5Var2 = b4gVar.a.f(2);
            }
            if (ex5Var == null) {
                ex5Var = b4gVar.a.f(1);
            }
            h(ex5.a(ex5Var, ex5Var2));
            ex5 ex5Var3 = this.b[i6i.a(16)];
            if (ex5Var3 != null) {
                g(ex5Var3);
            }
            ex5 ex5Var4 = this.b[i6i.a(32)];
            if (ex5Var4 != null) {
                e(ex5Var4);
            }
            ex5 ex5Var5 = this.b[i6i.a(64)];
            if (ex5Var5 != null) {
                i(ex5Var5);
            }
        }
    }

    public abstract b4g b();

    public void c(int i, ex5 ex5Var) {
        if (this.b == null) {
            this.b = new ex5[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[i6i.a(i2)] = ex5Var;
            }
        }
    }

    public void d(int i, ex5 ex5Var) {
        if (i != 8) {
            return;
        }
        ej6.j("Ignoring visibility inset not available for IME");
    }

    public abstract void f(ex5 ex5Var);

    public abstract void h(ex5 ex5Var);

    public r3g(b4g b4gVar) {
        this.a = b4gVar;
    }

    public void e(ex5 ex5Var) {
    }

    public void g(ex5 ex5Var) {
    }

    public void i(ex5 ex5Var) {
    }

    public void j(int i, boolean z) {
    }
}

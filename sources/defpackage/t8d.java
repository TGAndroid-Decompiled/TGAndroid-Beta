package defpackage;
public abstract class t8d {
    public final d9d a;
    public gu5[] b;

    public t8d() {
        this(new d9d());
    }

    public final void a() {
        gu5[] gu5VarArr = this.b;
        if (gu5VarArr != null) {
            gu5 gu5Var = gu5VarArr[0];
            gu5 gu5Var2 = gu5VarArr[1];
            d9d d9dVar = this.a;
            if (gu5Var2 == null) {
                gu5Var2 = d9dVar.a.f(2);
            }
            if (gu5Var == null) {
                gu5Var = d9dVar.a.f(1);
            }
            g(gu5.a(gu5Var, gu5Var2));
            gu5 gu5Var3 = this.b[w9f.a(16)];
            if (gu5Var3 != null) {
                f(gu5Var3);
            }
            gu5 gu5Var4 = this.b[w9f.a(32)];
            if (gu5Var4 != null) {
                d(gu5Var4);
            }
            gu5 gu5Var5 = this.b[w9f.a(64)];
            if (gu5Var5 != null) {
                h(gu5Var5);
            }
        }
    }

    public abstract d9d b();

    public void c(int i, gu5 gu5Var) {
        if (this.b == null) {
            this.b = new gu5[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[w9f.a(i2)] = gu5Var;
            }
        }
    }

    public abstract void e(gu5 gu5Var);

    public abstract void g(gu5 gu5Var);

    public t8d(d9d d9dVar) {
        this.a = d9dVar;
    }

    public void d(gu5 gu5Var) {
    }

    public void f(gu5 gu5Var) {
    }

    public void h(gu5 gu5Var) {
    }

    public void i(int i, boolean z) {
    }
}

package defpackage;
public abstract class t8d {
    public final d9d a;
    public eu5[] b;

    public t8d() {
        this(new d9d());
    }

    public final void a() {
        eu5[] eu5VarArr = this.b;
        if (eu5VarArr != null) {
            eu5 eu5Var = eu5VarArr[0];
            eu5 eu5Var2 = eu5VarArr[1];
            d9d d9dVar = this.a;
            if (eu5Var2 == null) {
                eu5Var2 = d9dVar.a.f(2);
            }
            if (eu5Var == null) {
                eu5Var = d9dVar.a.f(1);
            }
            g(eu5.a(eu5Var, eu5Var2));
            eu5 eu5Var3 = this.b[w9f.a(16)];
            if (eu5Var3 != null) {
                f(eu5Var3);
            }
            eu5 eu5Var4 = this.b[w9f.a(32)];
            if (eu5Var4 != null) {
                d(eu5Var4);
            }
            eu5 eu5Var5 = this.b[w9f.a(64)];
            if (eu5Var5 != null) {
                h(eu5Var5);
            }
        }
    }

    public abstract d9d b();

    public void c(int i, eu5 eu5Var) {
        if (this.b == null) {
            this.b = new eu5[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[w9f.a(i2)] = eu5Var;
            }
        }
    }

    public abstract void e(eu5 eu5Var);

    public abstract void g(eu5 eu5Var);

    public t8d(d9d d9dVar) {
        this.a = d9dVar;
    }

    public void d(eu5 eu5Var) {
    }

    public void f(eu5 eu5Var) {
    }

    public void h(eu5 eu5Var) {
    }

    public void i(int i, boolean z) {
    }
}

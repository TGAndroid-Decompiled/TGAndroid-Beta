package defpackage;
public abstract class u8d {
    public final e9d a;
    public fu5[] b;

    public u8d() {
        this(new e9d());
    }

    public final void a() {
        fu5[] fu5VarArr = this.b;
        if (fu5VarArr != null) {
            fu5 fu5Var = fu5VarArr[0];
            fu5 fu5Var2 = fu5VarArr[1];
            e9d e9dVar = this.a;
            if (fu5Var2 == null) {
                fu5Var2 = e9dVar.a.f(2);
            }
            if (fu5Var == null) {
                fu5Var = e9dVar.a.f(1);
            }
            g(fu5.a(fu5Var, fu5Var2));
            fu5 fu5Var3 = this.b[x9f.a(16)];
            if (fu5Var3 != null) {
                f(fu5Var3);
            }
            fu5 fu5Var4 = this.b[x9f.a(32)];
            if (fu5Var4 != null) {
                d(fu5Var4);
            }
            fu5 fu5Var5 = this.b[x9f.a(64)];
            if (fu5Var5 != null) {
                h(fu5Var5);
            }
        }
    }

    public abstract e9d b();

    public void c(int i, fu5 fu5Var) {
        if (this.b == null) {
            this.b = new fu5[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[x9f.a(i2)] = fu5Var;
            }
        }
    }

    public abstract void e(fu5 fu5Var);

    public abstract void g(fu5 fu5Var);

    public u8d(e9d e9dVar) {
        this.a = e9dVar;
    }

    public void d(fu5 fu5Var) {
    }

    public void f(fu5 fu5Var) {
    }

    public void h(fu5 fu5Var) {
    }

    public void i(int i, boolean z) {
    }
}

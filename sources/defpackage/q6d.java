package defpackage;
public abstract class q6d {
    public final a7d a;
    public os5[] b;

    public q6d() {
        this(new a7d());
    }

    public final void a() {
        os5[] os5VarArr = this.b;
        if (os5VarArr != null) {
            os5 os5Var = os5VarArr[0];
            os5 os5Var2 = os5VarArr[1];
            a7d a7dVar = this.a;
            if (os5Var2 == null) {
                os5Var2 = a7dVar.a.f(2);
            }
            if (os5Var == null) {
                os5Var = a7dVar.a.f(1);
            }
            g(os5.a(os5Var, os5Var2));
            os5 os5Var3 = this.b[t7f.a(16)];
            if (os5Var3 != null) {
                f(os5Var3);
            }
            os5 os5Var4 = this.b[t7f.a(32)];
            if (os5Var4 != null) {
                d(os5Var4);
            }
            os5 os5Var5 = this.b[t7f.a(64)];
            if (os5Var5 != null) {
                h(os5Var5);
            }
        }
    }

    public abstract a7d b();

    public void c(int i, os5 os5Var) {
        if (this.b == null) {
            this.b = new os5[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[t7f.a(i2)] = os5Var;
            }
        }
    }

    public abstract void e(os5 os5Var);

    public abstract void g(os5 os5Var);

    public q6d(a7d a7dVar) {
        this.a = a7dVar;
    }

    public void d(os5 os5Var) {
    }

    public void f(os5 os5Var) {
    }

    public void h(os5 os5Var) {
    }

    public void i(int i, boolean z) {
    }
}

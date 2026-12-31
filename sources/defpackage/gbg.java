package defpackage;
public abstract class gbg {
    public final qbg a;
    public ut5[] b;

    public gbg() {
        this(new qbg());
    }

    public final void a() {
        ut5[] ut5VarArr = this.b;
        if (ut5VarArr != null) {
            ut5 ut5Var = ut5VarArr[0];
            ut5 ut5Var2 = ut5VarArr[1];
            qbg qbgVar = this.a;
            if (ut5Var2 == null) {
                ut5Var2 = qbgVar.a.f(2);
            }
            if (ut5Var == null) {
                ut5Var = qbgVar.a.f(1);
            }
            h(ut5.a(ut5Var, ut5Var2));
            ut5 ut5Var3 = this.b[afi.a(16)];
            if (ut5Var3 != null) {
                g(ut5Var3);
            }
            ut5 ut5Var4 = this.b[afi.a(32)];
            if (ut5Var4 != null) {
                e(ut5Var4);
            }
            ut5 ut5Var5 = this.b[afi.a(64)];
            if (ut5Var5 != null) {
                i(ut5Var5);
            }
        }
    }

    public abstract qbg b();

    public void c(int i, ut5 ut5Var) {
        if (this.b == null) {
            this.b = new ut5[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[afi.a(i2)] = ut5Var;
            }
        }
    }

    public void d(int i, ut5 ut5Var) {
        if (i != 8) {
            return;
        }
        qf6.j("Ignoring visibility inset not available for IME");
    }

    public abstract void f(ut5 ut5Var);

    public abstract void h(ut5 ut5Var);

    public gbg(qbg qbgVar) {
        this.a = qbgVar;
    }

    public void e(ut5 ut5Var) {
    }

    public void g(ut5 ut5Var) {
    }

    public void i(ut5 ut5Var) {
    }

    public void j(int i, boolean z) {
    }
}

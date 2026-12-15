package defpackage;
public abstract class hdd {
    public final rdd a;
    public xw5[] b;

    public hdd() {
        this(new rdd());
    }

    public final void a() {
        xw5[] xw5VarArr = this.b;
        if (xw5VarArr != null) {
            xw5 xw5Var = xw5VarArr[0];
            xw5 xw5Var2 = xw5VarArr[1];
            rdd rddVar = this.a;
            if (xw5Var2 == null) {
                xw5Var2 = rddVar.a.f(2);
            }
            if (xw5Var == null) {
                xw5Var = rddVar.a.f(1);
            }
            h(xw5.a(xw5Var, xw5Var2));
            xw5 xw5Var3 = this.b[qef.a(16)];
            if (xw5Var3 != null) {
                g(xw5Var3);
            }
            xw5 xw5Var4 = this.b[qef.a(32)];
            if (xw5Var4 != null) {
                e(xw5Var4);
            }
            xw5 xw5Var5 = this.b[qef.a(64)];
            if (xw5Var5 != null) {
                i(xw5Var5);
            }
        }
    }

    public abstract rdd b();

    public void c(int i, xw5 xw5Var) {
        if (this.b == null) {
            this.b = new xw5[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[qef.a(i2)] = xw5Var;
            }
        }
    }

    public void d(int i, xw5 xw5Var) {
        if (i != 8) {
            return;
        }
        ji6.j("Ignoring visibility inset not available for IME");
    }

    public abstract void f(xw5 xw5Var);

    public abstract void h(xw5 xw5Var);

    public hdd(rdd rddVar) {
        this.a = rddVar;
    }

    public void e(xw5 xw5Var) {
    }

    public void g(xw5 xw5Var) {
    }

    public void i(xw5 xw5Var) {
    }

    public void j(int i, boolean z) {
    }
}

package defpackage;
public abstract class ddd {
    public final ndd a;
    public uw5[] b;

    public ddd() {
        this(new ndd());
    }

    public final void a() {
        uw5[] uw5VarArr = this.b;
        if (uw5VarArr != null) {
            uw5 uw5Var = uw5VarArr[0];
            uw5 uw5Var2 = uw5VarArr[1];
            ndd nddVar = this.a;
            if (uw5Var2 == null) {
                uw5Var2 = nddVar.a.f(2);
            }
            if (uw5Var == null) {
                uw5Var = nddVar.a.f(1);
            }
            h(uw5.a(uw5Var, uw5Var2));
            uw5 uw5Var3 = this.b[mef.a(16)];
            if (uw5Var3 != null) {
                g(uw5Var3);
            }
            uw5 uw5Var4 = this.b[mef.a(32)];
            if (uw5Var4 != null) {
                e(uw5Var4);
            }
            uw5 uw5Var5 = this.b[mef.a(64)];
            if (uw5Var5 != null) {
                i(uw5Var5);
            }
        }
    }

    public abstract ndd b();

    public void c(int i, uw5 uw5Var) {
        if (this.b == null) {
            this.b = new uw5[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[mef.a(i2)] = uw5Var;
            }
        }
    }

    public void d(int i, uw5 uw5Var) {
        if (i != 8) {
            return;
        }
        gi6.j("Ignoring visibility inset not available for IME");
    }

    public abstract void f(uw5 uw5Var);

    public abstract void h(uw5 uw5Var);

    public ddd(ndd nddVar) {
        this.a = nddVar;
    }

    public void e(uw5 uw5Var) {
    }

    public void g(uw5 uw5Var) {
    }

    public void i(uw5 uw5Var) {
    }

    public void j(int i, boolean z) {
    }
}

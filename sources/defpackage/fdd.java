package defpackage;
public abstract class fdd {
    public final pdd a;
    public vw5[] b;

    public fdd() {
        this(new pdd());
    }

    public final void a() {
        vw5[] vw5VarArr = this.b;
        if (vw5VarArr != null) {
            vw5 vw5Var = vw5VarArr[0];
            vw5 vw5Var2 = vw5VarArr[1];
            pdd pddVar = this.a;
            if (vw5Var2 == null) {
                vw5Var2 = pddVar.a.f(2);
            }
            if (vw5Var == null) {
                vw5Var = pddVar.a.f(1);
            }
            h(vw5.a(vw5Var, vw5Var2));
            vw5 vw5Var3 = this.b[oef.a(16)];
            if (vw5Var3 != null) {
                g(vw5Var3);
            }
            vw5 vw5Var4 = this.b[oef.a(32)];
            if (vw5Var4 != null) {
                e(vw5Var4);
            }
            vw5 vw5Var5 = this.b[oef.a(64)];
            if (vw5Var5 != null) {
                i(vw5Var5);
            }
        }
    }

    public abstract pdd b();

    public void c(int i, vw5 vw5Var) {
        if (this.b == null) {
            this.b = new vw5[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[oef.a(i2)] = vw5Var;
            }
        }
    }

    public void d(int i, vw5 vw5Var) {
        if (i != 8) {
            return;
        }
        hi6.j("Ignoring visibility inset not available for IME");
    }

    public abstract void f(vw5 vw5Var);

    public abstract void h(vw5 vw5Var);

    public fdd(pdd pddVar) {
        this.a = pddVar;
    }

    public void e(vw5 vw5Var) {
    }

    public void g(vw5 vw5Var) {
    }

    public void i(vw5 vw5Var) {
    }

    public void j(int i, boolean z) {
    }
}

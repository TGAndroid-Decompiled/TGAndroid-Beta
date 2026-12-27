package defpackage;
public abstract class m9f {
    public final w9f a;
    public t26[] b;

    public m9f() {
        this(new w9f());
    }

    public final void a() {
        t26[] t26VarArr = this.b;
        if (t26VarArr != null) {
            t26 t26Var = t26VarArr[0];
            t26 t26Var2 = t26VarArr[1];
            w9f w9fVar = this.a;
            if (t26Var2 == null) {
                t26Var2 = w9fVar.a.f(2);
            }
            if (t26Var == null) {
                t26Var = w9fVar.a.f(1);
            }
            h(t26.a(t26Var, t26Var2));
            t26 t26Var3 = this.b[lbh.a(16)];
            if (t26Var3 != null) {
                g(t26Var3);
            }
            t26 t26Var4 = this.b[lbh.a(32)];
            if (t26Var4 != null) {
                e(t26Var4);
            }
            t26 t26Var5 = this.b[lbh.a(64)];
            if (t26Var5 != null) {
                i(t26Var5);
            }
        }
    }

    public abstract w9f b();

    public void c(int i, t26 t26Var) {
        if (this.b == null) {
            this.b = new t26[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[lbh.a(i2)] = t26Var;
            }
        }
    }

    public void d(int i, t26 t26Var) {
        if (i != 8) {
            return;
        }
        po6.j("Ignoring visibility inset not available for IME");
    }

    public abstract void f(t26 t26Var);

    public abstract void h(t26 t26Var);

    public m9f(w9f w9fVar) {
        this.a = w9fVar;
    }

    public void e(t26 t26Var) {
    }

    public void g(t26 t26Var) {
    }

    public void i(t26 t26Var) {
    }

    public void j(int i, boolean z) {
    }
}

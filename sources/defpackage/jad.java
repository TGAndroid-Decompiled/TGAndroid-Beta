package defpackage;
public abstract class jad {
    public final tad a;
    public nu5[] b;

    public jad() {
        this(new tad());
    }

    public final void a() {
        nu5[] nu5VarArr = this.b;
        if (nu5VarArr != null) {
            nu5 nu5Var = nu5VarArr[0];
            nu5 nu5Var2 = nu5VarArr[1];
            tad tadVar = this.a;
            if (nu5Var2 == null) {
                nu5Var2 = tadVar.a.f(2);
            }
            if (nu5Var == null) {
                nu5Var = tadVar.a.f(1);
            }
            g(nu5.a(nu5Var, nu5Var2));
            nu5 nu5Var3 = this.b[obf.a(16)];
            if (nu5Var3 != null) {
                f(nu5Var3);
            }
            nu5 nu5Var4 = this.b[obf.a(32)];
            if (nu5Var4 != null) {
                d(nu5Var4);
            }
            nu5 nu5Var5 = this.b[obf.a(64)];
            if (nu5Var5 != null) {
                h(nu5Var5);
            }
        }
    }

    public abstract tad b();

    public void c(int i, nu5 nu5Var) {
        if (this.b == null) {
            this.b = new nu5[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[obf.a(i2)] = nu5Var;
            }
        }
    }

    public abstract void e(nu5 nu5Var);

    public abstract void g(nu5 nu5Var);

    public jad(tad tadVar) {
        this.a = tadVar;
    }

    public void d(nu5 nu5Var) {
    }

    public void f(nu5 nu5Var) {
    }

    public void h(nu5 nu5Var) {
    }

    public void i(int i, boolean z) {
    }
}

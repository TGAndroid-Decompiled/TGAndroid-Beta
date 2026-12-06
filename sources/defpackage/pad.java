package defpackage;
public abstract class pad {
    public final zad a;
    public uu5[] b;

    public pad() {
        this(new zad());
    }

    public final void a() {
        uu5[] uu5VarArr = this.b;
        if (uu5VarArr != null) {
            uu5 uu5Var = uu5VarArr[0];
            uu5 uu5Var2 = uu5VarArr[1];
            zad zadVar = this.a;
            if (uu5Var2 == null) {
                uu5Var2 = zadVar.a.f(2);
            }
            if (uu5Var == null) {
                uu5Var = zadVar.a.f(1);
            }
            g(uu5.a(uu5Var, uu5Var2));
            uu5 uu5Var3 = this.b[ubf.a(16)];
            if (uu5Var3 != null) {
                f(uu5Var3);
            }
            uu5 uu5Var4 = this.b[ubf.a(32)];
            if (uu5Var4 != null) {
                d(uu5Var4);
            }
            uu5 uu5Var5 = this.b[ubf.a(64)];
            if (uu5Var5 != null) {
                h(uu5Var5);
            }
        }
    }

    public abstract zad b();

    public void c(int i, uu5 uu5Var) {
        if (this.b == null) {
            this.b = new uu5[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[ubf.a(i2)] = uu5Var;
            }
        }
    }

    public abstract void e(uu5 uu5Var);

    public abstract void g(uu5 uu5Var);

    public pad(zad zadVar) {
        this.a = zadVar;
    }

    public void d(uu5 uu5Var) {
    }

    public void f(uu5 uu5Var) {
    }

    public void h(uu5 uu5Var) {
    }

    public void i(int i, boolean z) {
    }
}

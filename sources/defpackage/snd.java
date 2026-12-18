package defpackage;
public abstract class snd {
    public final cod a;
    public u16[] b;

    public snd() {
        this(new cod());
    }

    public final void a() {
        u16[] u16VarArr = this.b;
        if (u16VarArr != null) {
            u16 u16Var = u16VarArr[0];
            u16 u16Var2 = u16VarArr[1];
            cod codVar = this.a;
            if (u16Var2 == null) {
                u16Var2 = codVar.a.f(2);
            }
            if (u16Var == null) {
                u16Var = codVar.a.f(1);
            }
            h(u16.a(u16Var, u16Var2));
            u16 u16Var3 = this.b[npf.a(16)];
            if (u16Var3 != null) {
                g(u16Var3);
            }
            u16 u16Var4 = this.b[npf.a(32)];
            if (u16Var4 != null) {
                e(u16Var4);
            }
            u16 u16Var5 = this.b[npf.a(64)];
            if (u16Var5 != null) {
                i(u16Var5);
            }
        }
    }

    public abstract cod b();

    public void c(int i, u16 u16Var) {
        if (this.b == null) {
            this.b = new u16[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[npf.a(i2)] = u16Var;
            }
        }
    }

    public void d(int i, u16 u16Var) {
        if (i != 8) {
            return;
        }
        nn6.k("Ignoring visibility inset not available for IME");
    }

    public abstract void f(u16 u16Var);

    public abstract void h(u16 u16Var);

    public snd(cod codVar) {
        this.a = codVar;
    }

    public void e(u16 u16Var) {
    }

    public void g(u16 u16Var) {
    }

    public void i(u16 u16Var) {
    }

    public void j(int i, boolean z) {
    }
}

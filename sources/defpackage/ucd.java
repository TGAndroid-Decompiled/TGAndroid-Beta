package defpackage;
public abstract class ucd {
    public final edd a;
    public sw5[] b;

    public ucd() {
        this(new edd());
    }

    public final void a() {
        sw5[] sw5VarArr = this.b;
        if (sw5VarArr != null) {
            sw5 sw5Var = sw5VarArr[0];
            sw5 sw5Var2 = sw5VarArr[1];
            edd eddVar = this.a;
            if (sw5Var2 == null) {
                sw5Var2 = eddVar.a.f(2);
            }
            if (sw5Var == null) {
                sw5Var = eddVar.a.f(1);
            }
            h(sw5.a(sw5Var, sw5Var2));
            sw5 sw5Var3 = this.b[cef.a(16)];
            if (sw5Var3 != null) {
                g(sw5Var3);
            }
            sw5 sw5Var4 = this.b[cef.a(32)];
            if (sw5Var4 != null) {
                e(sw5Var4);
            }
            sw5 sw5Var5 = this.b[cef.a(64)];
            if (sw5Var5 != null) {
                i(sw5Var5);
            }
        }
    }

    public abstract edd b();

    public void c(int i, sw5 sw5Var) {
        if (this.b == null) {
            this.b = new sw5[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[cef.a(i2)] = sw5Var;
            }
        }
    }

    public void d(int i, sw5 sw5Var) {
        if (i != 8) {
            return;
        }
        ei6.j("Ignoring visibility inset not available for IME");
    }

    public abstract void f(sw5 sw5Var);

    public abstract void h(sw5 sw5Var);

    public ucd(edd eddVar) {
        this.a = eddVar;
    }

    public void e(sw5 sw5Var) {
    }

    public void g(sw5 sw5Var) {
    }

    public void i(sw5 sw5Var) {
    }

    public void j(int i, boolean z) {
    }
}

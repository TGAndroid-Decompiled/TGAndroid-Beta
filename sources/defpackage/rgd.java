package defpackage;
public abstract class rgd {
    public final bhd a;
    public hx5[] b;

    public rgd() {
        this(new bhd());
    }

    public final void a() {
        hx5[] hx5VarArr = this.b;
        if (hx5VarArr != null) {
            hx5 hx5Var = hx5VarArr[0];
            hx5 hx5Var2 = hx5VarArr[1];
            bhd bhdVar = this.a;
            if (hx5Var2 == null) {
                hx5Var2 = bhdVar.a.f(2);
            }
            if (hx5Var == null) {
                hx5Var = bhdVar.a.f(1);
            }
            h(hx5.a(hx5Var, hx5Var2));
            hx5 hx5Var3 = this.b[thf.a(16)];
            if (hx5Var3 != null) {
                g(hx5Var3);
            }
            hx5 hx5Var4 = this.b[thf.a(32)];
            if (hx5Var4 != null) {
                e(hx5Var4);
            }
            hx5 hx5Var5 = this.b[thf.a(64)];
            if (hx5Var5 != null) {
                i(hx5Var5);
            }
        }
    }

    public abstract bhd b();

    public void c(int i, hx5 hx5Var) {
        if (this.b == null) {
            this.b = new hx5[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[thf.a(i2)] = hx5Var;
            }
        }
    }

    public void d(int i, hx5 hx5Var) {
        if (i != 8) {
            return;
        }
        vi6.i("Ignoring visibility inset not available for IME");
    }

    public abstract void f(hx5 hx5Var);

    public abstract void h(hx5 hx5Var);

    public rgd(bhd bhdVar) {
        this.a = bhdVar;
    }

    public void e(hx5 hx5Var) {
    }

    public void g(hx5 hx5Var) {
    }

    public void i(hx5 hx5Var) {
    }

    public void j(int i, boolean z) {
    }
}

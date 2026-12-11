package defpackage;
public abstract class abd {
    public final kbd a;
    public xv5[] b;

    public abd() {
        this(new kbd());
    }

    public final void a() {
        xv5[] xv5VarArr = this.b;
        if (xv5VarArr != null) {
            xv5 xv5Var = xv5VarArr[0];
            xv5 xv5Var2 = xv5VarArr[1];
            kbd kbdVar = this.a;
            if (xv5Var2 == null) {
                xv5Var2 = kbdVar.a.f(2);
            }
            if (xv5Var == null) {
                xv5Var = kbdVar.a.f(1);
            }
            h(xv5.a(xv5Var, xv5Var2));
            xv5 xv5Var3 = this.b[icf.a(16)];
            if (xv5Var3 != null) {
                g(xv5Var3);
            }
            xv5 xv5Var4 = this.b[icf.a(32)];
            if (xv5Var4 != null) {
                e(xv5Var4);
            }
            xv5 xv5Var5 = this.b[icf.a(64)];
            if (xv5Var5 != null) {
                i(xv5Var5);
            }
        }
    }

    public abstract kbd b();

    public void c(int i, xv5 xv5Var) {
        if (this.b == null) {
            this.b = new xv5[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[icf.a(i2)] = xv5Var;
            }
        }
    }

    public void d(int i, xv5 xv5Var) {
        if (i != 8) {
            return;
        }
        ih6.i("Ignoring visibility inset not available for IME");
    }

    public abstract void f(xv5 xv5Var);

    public abstract void h(xv5 xv5Var);

    public abd(kbd kbdVar) {
        this.a = kbdVar;
    }

    public void e(xv5 xv5Var) {
    }

    public void g(xv5 xv5Var) {
    }

    public void i(xv5 xv5Var) {
    }

    public void j(int i, boolean z) {
    }
}

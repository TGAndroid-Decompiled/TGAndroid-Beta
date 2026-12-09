package defpackage;
public abstract class ibd {
    public final sbd a;
    public yv5[] b;

    public ibd() {
        this(new sbd());
    }

    public final void a() {
        yv5[] yv5VarArr = this.b;
        if (yv5VarArr != null) {
            yv5 yv5Var = yv5VarArr[0];
            yv5 yv5Var2 = yv5VarArr[1];
            sbd sbdVar = this.a;
            if (yv5Var2 == null) {
                yv5Var2 = sbdVar.a.f(2);
            }
            if (yv5Var == null) {
                yv5Var = sbdVar.a.f(1);
            }
            g(yv5.a(yv5Var, yv5Var2));
            yv5 yv5Var3 = this.b[qcf.a(16)];
            if (yv5Var3 != null) {
                f(yv5Var3);
            }
            yv5 yv5Var4 = this.b[qcf.a(32)];
            if (yv5Var4 != null) {
                d(yv5Var4);
            }
            yv5 yv5Var5 = this.b[qcf.a(64)];
            if (yv5Var5 != null) {
                h(yv5Var5);
            }
        }
    }

    public abstract sbd b();

    public void c(int i, yv5 yv5Var) {
        if (this.b == null) {
            this.b = new yv5[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[qcf.a(i2)] = yv5Var;
            }
        }
    }

    public abstract void e(yv5 yv5Var);

    public abstract void g(yv5 yv5Var);

    public ibd(sbd sbdVar) {
        this.a = sbdVar;
    }

    public void d(yv5 yv5Var) {
    }

    public void f(yv5 yv5Var) {
    }

    public void h(yv5 yv5Var) {
    }

    public void i(int i, boolean z) {
    }
}

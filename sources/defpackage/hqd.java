package defpackage;
public abstract class hqd {
    public final rqd a;
    public b36[] b;

    public hqd() {
        this(new rqd());
    }

    public final void a() {
        b36[] b36VarArr = this.b;
        if (b36VarArr != null) {
            b36 b36Var = b36VarArr[0];
            b36 b36Var2 = b36VarArr[1];
            rqd rqdVar = this.a;
            if (b36Var2 == null) {
                b36Var2 = rqdVar.a.f(2);
            }
            if (b36Var == null) {
                b36Var = rqdVar.a.f(1);
            }
            h(b36.a(b36Var, b36Var2));
            b36 b36Var3 = this.b[asf.a(16)];
            if (b36Var3 != null) {
                g(b36Var3);
            }
            b36 b36Var4 = this.b[asf.a(32)];
            if (b36Var4 != null) {
                e(b36Var4);
            }
            b36 b36Var5 = this.b[asf.a(64)];
            if (b36Var5 != null) {
                i(b36Var5);
            }
        }
    }

    public abstract rqd b();

    public void c(int i, b36 b36Var) {
        if (this.b == null) {
            this.b = new b36[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[asf.a(i2)] = b36Var;
            }
        }
    }

    public void d(int i, b36 b36Var) {
        if (i != 8) {
            return;
        }
        wo6.j("Ignoring visibility inset not available for IME");
    }

    public abstract void f(b36 b36Var);

    public abstract void h(b36 b36Var);

    public hqd(rqd rqdVar) {
        this.a = rqdVar;
    }

    public void e(b36 b36Var) {
    }

    public void g(b36 b36Var) {
    }

    public void i(b36 b36Var) {
    }

    public void j(int i, boolean z) {
    }
}

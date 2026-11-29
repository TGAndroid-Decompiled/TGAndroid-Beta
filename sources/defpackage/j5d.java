package defpackage;
public abstract class j5d {
    public final t5d a;
    public gs5[] b;

    public j5d() {
        this(new t5d());
    }

    public final void a() {
        gs5[] gs5VarArr = this.b;
        if (gs5VarArr != null) {
            gs5 gs5Var = gs5VarArr[0];
            gs5 gs5Var2 = gs5VarArr[1];
            t5d t5dVar = this.a;
            if (gs5Var2 == null) {
                gs5Var2 = t5dVar.a.f(2);
            }
            if (gs5Var == null) {
                gs5Var = t5dVar.a.f(1);
            }
            g(gs5.a(gs5Var, gs5Var2));
            gs5 gs5Var3 = this.b[l6f.a(16)];
            if (gs5Var3 != null) {
                f(gs5Var3);
            }
            gs5 gs5Var4 = this.b[l6f.a(32)];
            if (gs5Var4 != null) {
                d(gs5Var4);
            }
            gs5 gs5Var5 = this.b[l6f.a(64)];
            if (gs5Var5 != null) {
                h(gs5Var5);
            }
        }
    }

    public abstract t5d b();

    public void c(int i, gs5 gs5Var) {
        if (this.b == null) {
            this.b = new gs5[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[l6f.a(i2)] = gs5Var;
            }
        }
    }

    public abstract void e(gs5 gs5Var);

    public abstract void g(gs5 gs5Var);

    public j5d(t5d t5dVar) {
        this.a = t5dVar;
    }

    public void d(gs5 gs5Var) {
    }

    public void f(gs5 gs5Var) {
    }

    public void h(gs5 gs5Var) {
    }

    public void i(int i, boolean z) {
    }
}

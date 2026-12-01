package defpackage;
public abstract class v7d {
    public final f8d a;
    public kt5[] b;

    public v7d() {
        this(new f8d());
    }

    public final void a() {
        kt5[] kt5VarArr = this.b;
        if (kt5VarArr != null) {
            kt5 kt5Var = kt5VarArr[0];
            kt5 kt5Var2 = kt5VarArr[1];
            f8d f8dVar = this.a;
            if (kt5Var2 == null) {
                kt5Var2 = f8dVar.a.f(2);
            }
            if (kt5Var == null) {
                kt5Var = f8dVar.a.f(1);
            }
            g(kt5.a(kt5Var, kt5Var2));
            kt5 kt5Var3 = this.b[x8f.a(16)];
            if (kt5Var3 != null) {
                f(kt5Var3);
            }
            kt5 kt5Var4 = this.b[x8f.a(32)];
            if (kt5Var4 != null) {
                d(kt5Var4);
            }
            kt5 kt5Var5 = this.b[x8f.a(64)];
            if (kt5Var5 != null) {
                h(kt5Var5);
            }
        }
    }

    public abstract f8d b();

    public void c(int i, kt5 kt5Var) {
        if (this.b == null) {
            this.b = new kt5[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[x8f.a(i2)] = kt5Var;
            }
        }
    }

    public abstract void e(kt5 kt5Var);

    public abstract void g(kt5 kt5Var);

    public v7d(f8d f8dVar) {
        this.a = f8dVar;
    }

    public void d(kt5 kt5Var) {
    }

    public void f(kt5 kt5Var) {
    }

    public void h(kt5 kt5Var) {
    }

    public void i(int i, boolean z) {
    }
}

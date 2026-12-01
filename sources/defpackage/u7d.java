package defpackage;
public abstract class u7d {
    public final e8d a;
    public lt5[] b;

    public u7d() {
        this(new e8d());
    }

    public final void a() {
        lt5[] lt5VarArr = this.b;
        if (lt5VarArr != null) {
            lt5 lt5Var = lt5VarArr[0];
            lt5 lt5Var2 = lt5VarArr[1];
            e8d e8dVar = this.a;
            if (lt5Var2 == null) {
                lt5Var2 = e8dVar.a.f(2);
            }
            if (lt5Var == null) {
                lt5Var = e8dVar.a.f(1);
            }
            g(lt5.a(lt5Var, lt5Var2));
            lt5 lt5Var3 = this.b[w8f.a(16)];
            if (lt5Var3 != null) {
                f(lt5Var3);
            }
            lt5 lt5Var4 = this.b[w8f.a(32)];
            if (lt5Var4 != null) {
                d(lt5Var4);
            }
            lt5 lt5Var5 = this.b[w8f.a(64)];
            if (lt5Var5 != null) {
                h(lt5Var5);
            }
        }
    }

    public abstract e8d b();

    public void c(int i, lt5 lt5Var) {
        if (this.b == null) {
            this.b = new lt5[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[w8f.a(i2)] = lt5Var;
            }
        }
    }

    public abstract void e(lt5 lt5Var);

    public abstract void g(lt5 lt5Var);

    public u7d(e8d e8dVar) {
        this.a = e8dVar;
    }

    public void d(lt5 lt5Var) {
    }

    public void f(lt5 lt5Var) {
    }

    public void h(lt5 lt5Var) {
    }

    public void i(int i, boolean z) {
    }
}

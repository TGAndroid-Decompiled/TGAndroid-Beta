package defpackage;
public final class u27 extends exb {
    public final exb e;
    public final er5 f;
    public final er5 g;

    public u27(exb exbVar, er5 er5Var, er5 er5Var2) {
        this.e = exbVar;
        this.f = er5Var;
        this.g = er5Var2;
    }

    @Override
    public final int a(boolean z) {
        return this.e.a(z);
    }

    @Override
    public final int b(Object obj) {
        Object obj2;
        boolean z = obj instanceof String;
        exb exbVar = this.e;
        if (z && (obj2 = ((ce9) this.g).n.get(obj)) != null) {
            return exbVar.b(obj2);
        }
        return exbVar.b(obj);
    }

    @Override
    public final int c(boolean z) {
        return this.e.c(z);
    }

    @Override
    public final int e(int i, int i2, boolean z) {
        return this.e.e(i, i2, z);
    }

    @Override
    public final bxb f(int i, bxb bxbVar, boolean z) {
        String str;
        String str2;
        this.e.f(i, bxbVar, z);
        if (z) {
            Object obj = bxbVar.a;
            er5 er5Var = this.g;
            if (obj != null && (str2 = (String) er5Var.get(obj)) != null) {
                bxbVar.a = str2;
            }
            Object obj2 = bxbVar.b;
            if (obj2 != null && (str = (String) er5Var.get(obj2)) != null) {
                bxbVar.b = str;
            }
        }
        return bxbVar;
    }

    @Override
    public final int h() {
        return this.e.h();
    }

    @Override
    public final int k(int i, int i2, boolean z) {
        return this.e.k(i, i2, z);
    }

    @Override
    public final Object l(int i) {
        Object l = this.e.l(i);
        String str = (String) this.g.get(l);
        if (str == null) {
            return l;
        }
        return str;
    }

    @Override
    public final dxb m(int i, dxb dxbVar, long j) {
        String str;
        this.e.m(i, dxbVar, j);
        Object obj = dxbVar.a;
        if (obj != null && (str = (String) this.f.get(obj)) != null) {
            dxbVar.a = str;
        }
        return dxbVar;
    }

    @Override
    public final int o() {
        return this.e.o();
    }
}

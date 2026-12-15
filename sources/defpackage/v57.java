package defpackage;
public final class v57 extends h2c {
    public final h2c e;
    public final ou5 f;
    public final ou5 g;

    public v57(h2c h2cVar, ou5 ou5Var, ou5 ou5Var2) {
        this.e = h2cVar;
        this.f = ou5Var;
        this.g = ou5Var2;
    }

    @Override
    public final int a(boolean z) {
        return this.e.a(z);
    }

    @Override
    public final int b(Object obj) {
        Object obj2;
        boolean z = obj instanceof String;
        h2c h2cVar = this.e;
        if (z && (obj2 = ((hi9) this.g).n.get(obj)) != null) {
            return h2cVar.b(obj2);
        }
        return h2cVar.b(obj);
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
    public final e2c f(int i, e2c e2cVar, boolean z) {
        String str;
        String str2;
        this.e.f(i, e2cVar, z);
        if (z) {
            Object obj = e2cVar.a;
            ou5 ou5Var = this.g;
            if (obj != null && (str2 = (String) ou5Var.get(obj)) != null) {
                e2cVar.a = str2;
            }
            Object obj2 = e2cVar.b;
            if (obj2 != null && (str = (String) ou5Var.get(obj2)) != null) {
                e2cVar.b = str;
            }
        }
        return e2cVar;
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
    public final g2c m(int i, g2c g2cVar, long j) {
        String str;
        this.e.m(i, g2cVar, j);
        Object obj = g2cVar.a;
        if (obj != null && (str = (String) this.f.get(obj)) != null) {
            g2cVar.a = str;
        }
        return g2cVar;
    }

    @Override
    public final int o() {
        return this.e.o();
    }
}

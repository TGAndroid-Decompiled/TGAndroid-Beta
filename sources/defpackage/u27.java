package defpackage;
public final class u27 extends zwb {
    public final zwb e;
    public final er5 f;
    public final er5 g;

    public u27(zwb zwbVar, er5 er5Var, er5 er5Var2) {
        this.e = zwbVar;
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
        zwb zwbVar = this.e;
        if (z && (obj2 = ((yd9) this.g).n.get(obj)) != null) {
            return zwbVar.b(obj2);
        }
        return zwbVar.b(obj);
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
    public final wwb f(int i, wwb wwbVar, boolean z) {
        String str;
        String str2;
        this.e.f(i, wwbVar, z);
        if (z) {
            Object obj = wwbVar.a;
            er5 er5Var = this.g;
            if (obj != null && (str2 = (String) er5Var.get(obj)) != null) {
                wwbVar.a = str2;
            }
            Object obj2 = wwbVar.b;
            if (obj2 != null && (str = (String) er5Var.get(obj2)) != null) {
                wwbVar.b = str;
            }
        }
        return wwbVar;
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
    public final ywb m(int i, ywb ywbVar, long j) {
        String str;
        this.e.m(i, ywbVar, j);
        Object obj = ywbVar.a;
        if (obj != null && (str = (String) this.f.get(obj)) != null) {
            ywbVar.a = str;
        }
        return ywbVar;
    }

    @Override
    public final int o() {
        return this.e.o();
    }
}

package defpackage;
public final class f47 extends uzb {
    public final uzb e;
    public final os5 f;
    public final os5 g;

    public f47(uzb uzbVar, os5 os5Var, os5 os5Var2) {
        this.e = uzbVar;
        this.f = os5Var;
        this.g = os5Var2;
    }

    @Override
    public final int a(boolean z) {
        return this.e.a(z);
    }

    @Override
    public final int b(Object obj) {
        Object obj2;
        boolean z = obj instanceof String;
        uzb uzbVar = this.e;
        if (z && (obj2 = ((hg9) this.g).n.get(obj)) != null) {
            return uzbVar.b(obj2);
        }
        return uzbVar.b(obj);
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
    public final rzb f(int i, rzb rzbVar, boolean z) {
        String str;
        String str2;
        this.e.f(i, rzbVar, z);
        if (z) {
            Object obj = rzbVar.a;
            os5 os5Var = this.g;
            if (obj != null && (str2 = (String) os5Var.get(obj)) != null) {
                rzbVar.a = str2;
            }
            Object obj2 = rzbVar.b;
            if (obj2 != null && (str = (String) os5Var.get(obj2)) != null) {
                rzbVar.b = str;
            }
        }
        return rzbVar;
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
    public final tzb m(int i, tzb tzbVar, long j) {
        String str;
        this.e.m(i, tzbVar, j);
        Object obj = tzbVar.a;
        if (obj != null && (str = (String) this.f.get(obj)) != null) {
            tzbVar.a = str;
        }
        return tzbVar;
    }

    @Override
    public final int o() {
        return this.e.o();
    }
}

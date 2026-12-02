package defpackage;
public final class o37 extends xxb {
    public final xxb e;
    public final zr5 f;
    public final zr5 g;

    public o37(xxb xxbVar, zr5 zr5Var, zr5 zr5Var2) {
        this.e = xxbVar;
        this.f = zr5Var;
        this.g = zr5Var2;
    }

    @Override
    public final int a(boolean z) {
        return this.e.a(z);
    }

    @Override
    public final int b(Object obj) {
        Object obj2;
        boolean z = obj instanceof String;
        xxb xxbVar = this.e;
        if (z && (obj2 = ((se9) this.g).n.get(obj)) != null) {
            return xxbVar.b(obj2);
        }
        return xxbVar.b(obj);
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
    public final uxb f(int i, uxb uxbVar, boolean z) {
        String str;
        String str2;
        this.e.f(i, uxbVar, z);
        if (z) {
            Object obj = uxbVar.a;
            zr5 zr5Var = this.g;
            if (obj != null && (str2 = (String) zr5Var.get(obj)) != null) {
                uxbVar.a = str2;
            }
            Object obj2 = uxbVar.b;
            if (obj2 != null && (str = (String) zr5Var.get(obj2)) != null) {
                uxbVar.b = str;
            }
        }
        return uxbVar;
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
    public final wxb m(int i, wxb wxbVar, long j) {
        String str;
        this.e.m(i, wxbVar, j);
        Object obj = wxbVar.a;
        if (obj != null && (str = (String) this.f.get(obj)) != null) {
            wxbVar.a = str;
        }
        return wxbVar;
    }

    @Override
    public final int o() {
        return this.e.o();
    }
}

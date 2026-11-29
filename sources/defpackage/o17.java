package defpackage;
public final class o17 extends cvb {
    public final cvb e;
    public final aq5 f;
    public final aq5 g;

    public o17(cvb cvbVar, aq5 aq5Var, aq5 aq5Var2) {
        this.e = cvbVar;
        this.f = aq5Var;
        this.g = aq5Var2;
    }

    @Override
    public final int a(boolean z) {
        return this.e.a(z);
    }

    @Override
    public final int b(Object obj) {
        Object obj2;
        boolean z = obj instanceof String;
        cvb cvbVar = this.e;
        if (z && (obj2 = ((ac9) this.g).n.get(obj)) != null) {
            return cvbVar.b(obj2);
        }
        return cvbVar.b(obj);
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
    public final zub f(int i, zub zubVar, boolean z) {
        String str;
        String str2;
        this.e.f(i, zubVar, z);
        if (z) {
            Object obj = zubVar.a;
            aq5 aq5Var = this.g;
            if (obj != null && (str2 = (String) aq5Var.get(obj)) != null) {
                zubVar.a = str2;
            }
            Object obj2 = zubVar.b;
            if (obj2 != null && (str = (String) aq5Var.get(obj2)) != null) {
                zubVar.b = str;
            }
        }
        return zubVar;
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
    public final bvb m(int i, bvb bvbVar, long j) {
        String str;
        this.e.m(i, bvbVar, j);
        Object obj = bvbVar.a;
        if (obj != null && (str = (String) this.f.get(obj)) != null) {
            bvbVar.a = str;
        }
        return bvbVar;
    }

    @Override
    public final int o() {
        return this.e.o();
    }
}

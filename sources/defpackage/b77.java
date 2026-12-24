package defpackage;
public final class b77 extends y4c {
    public final y4c e;
    public final bv5 f;
    public final bv5 g;

    public b77(y4c y4cVar, bv5 bv5Var, bv5 bv5Var2) {
        this.e = y4cVar;
        this.f = bv5Var;
        this.g = bv5Var2;
    }

    @Override
    public final int a(boolean z) {
        return this.e.a(z);
    }

    @Override
    public final int b(Object obj) {
        Object obj2;
        boolean z = obj instanceof String;
        y4c y4cVar = this.e;
        if (z && (obj2 = ((fk9) this.g).n.get(obj)) != null) {
            return y4cVar.b(obj2);
        }
        return y4cVar.b(obj);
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
    public final v4c f(int i, v4c v4cVar, boolean z) {
        String str;
        String str2;
        this.e.f(i, v4cVar, z);
        if (z) {
            Object obj = v4cVar.a;
            bv5 bv5Var = this.g;
            if (obj != null && (str2 = (String) bv5Var.get(obj)) != null) {
                v4cVar.a = str2;
            }
            Object obj2 = v4cVar.b;
            if (obj2 != null && (str = (String) bv5Var.get(obj2)) != null) {
                v4cVar.b = str;
            }
        }
        return v4cVar;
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
    public final x4c m(int i, x4c x4cVar, long j) {
        String str;
        this.e.m(i, x4cVar, j);
        Object obj = x4cVar.a;
        if (obj != null && (str = (String) this.f.get(obj)) != null) {
            x4cVar.a = str;
        }
        return x4cVar;
    }

    @Override
    public final int o() {
        return this.e.o();
    }
}

package defpackage;
public final class j57 extends o0c {
    public final o0c e;
    public final st5 f;
    public final st5 g;

    public j57(o0c o0cVar, st5 st5Var, st5 st5Var2) {
        this.e = o0cVar;
        this.f = st5Var;
        this.g = st5Var2;
    }

    @Override
    public final int a(boolean z) {
        return this.e.a(z);
    }

    @Override
    public final int b(Object obj) {
        Object obj2;
        boolean z = obj instanceof String;
        o0c o0cVar = this.e;
        if (z && (obj2 = ((lh9) this.g).n.get(obj)) != null) {
            return o0cVar.b(obj2);
        }
        return o0cVar.b(obj);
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
    public final l0c f(int i, l0c l0cVar, boolean z) {
        String str;
        String str2;
        this.e.f(i, l0cVar, z);
        if (z) {
            Object obj = l0cVar.a;
            st5 st5Var = this.g;
            if (obj != null && (str2 = (String) st5Var.get(obj)) != null) {
                l0cVar.a = str2;
            }
            Object obj2 = l0cVar.b;
            if (obj2 != null && (str = (String) st5Var.get(obj2)) != null) {
                l0cVar.b = str;
            }
        }
        return l0cVar;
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
    public final n0c m(int i, n0c n0cVar, long j) {
        String str;
        this.e.m(i, n0cVar, j);
        Object obj = n0cVar.a;
        if (obj != null && (str = (String) this.f.get(obj)) != null) {
            n0cVar.a = str;
        }
        return n0cVar;
    }

    @Override
    public final int o() {
        return this.e.o();
    }
}

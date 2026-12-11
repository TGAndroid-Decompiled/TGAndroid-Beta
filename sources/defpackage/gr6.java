package defpackage;

import j$.util.Objects;
public final class gr6 extends fs4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public gr6(j0c j0cVar, Object obj, Object obj2) {
        super(j0cVar);
        this.f = obj;
        this.g = obj2;
    }

    @Override
    public final int b(Object obj) {
        Object obj2;
        if (h == obj && (obj2 = this.g) != null) {
            obj = obj2;
        }
        return this.e.b(obj);
    }

    @Override
    public final g0c f(int i, g0c g0cVar, boolean z) {
        this.e.f(i, g0cVar, z);
        if (Objects.equals(g0cVar.b, this.g) && z) {
            g0cVar.b = h;
        }
        return g0cVar;
    }

    @Override
    public final Object l(int i) {
        Object l = this.e.l(i);
        if (Objects.equals(l, this.g)) {
            return h;
        }
        return l;
    }

    @Override
    public final i0c m(int i, i0c i0cVar, long j) {
        this.e.m(i, i0cVar, j);
        if (Objects.equals(i0cVar.a, this.f)) {
            i0cVar.a = i0c.p;
        }
        return i0cVar;
    }
}

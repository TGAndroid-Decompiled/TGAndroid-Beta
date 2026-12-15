package defpackage;

import j$.util.Objects;
public final class cs6 extends us4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public cs6(h2c h2cVar, Object obj, Object obj2) {
        super(h2cVar);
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
    public final e2c f(int i, e2c e2cVar, boolean z) {
        this.e.f(i, e2cVar, z);
        if (Objects.equals(e2cVar.b, this.g) && z) {
            e2cVar.b = h;
        }
        return e2cVar;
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
    public final g2c m(int i, g2c g2cVar, long j) {
        this.e.m(i, g2cVar, j);
        if (Objects.equals(g2cVar.a, this.f)) {
            g2cVar.a = g2c.p;
        }
        return g2cVar;
    }
}

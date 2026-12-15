package defpackage;

import j$.util.Objects;
public final class fs6 extends vs4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public fs6(l2c l2cVar, Object obj, Object obj2) {
        super(l2cVar);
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
    public final i2c f(int i, i2c i2cVar, boolean z) {
        this.e.f(i, i2cVar, z);
        if (Objects.equals(i2cVar.b, this.g) && z) {
            i2cVar.b = h;
        }
        return i2cVar;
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
    public final k2c m(int i, k2c k2cVar, long j) {
        this.e.m(i, k2cVar, j);
        if (Objects.equals(k2cVar.a, this.f)) {
            k2cVar.a = k2c.p;
        }
        return k2cVar;
    }
}

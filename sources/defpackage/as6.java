package defpackage;

import j$.util.Objects;
public final class as6 extends ss4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public as6(a2c a2cVar, Object obj, Object obj2) {
        super(a2cVar);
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
    public final x1c f(int i, x1c x1cVar, boolean z) {
        this.e.f(i, x1cVar, z);
        if (Objects.equals(x1cVar.b, this.g) && z) {
            x1cVar.b = h;
        }
        return x1cVar;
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
    public final z1c m(int i, z1c z1cVar, long j) {
        this.e.m(i, z1cVar, j);
        if (Objects.equals(z1cVar.a, this.f)) {
            z1cVar.a = z1c.p;
        }
        return z1cVar;
    }
}

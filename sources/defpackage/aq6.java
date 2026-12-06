package defpackage;

import j$.util.Objects;
public final class aq6 extends bs4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public aq6(uzb uzbVar, Object obj, Object obj2) {
        super(uzbVar);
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
    public final rzb f(int i, rzb rzbVar, boolean z) {
        this.e.f(i, rzbVar, z);
        if (Objects.equals(rzbVar.b, this.g) && z) {
            rzbVar.b = h;
        }
        return rzbVar;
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
    public final tzb m(int i, tzb tzbVar, long j) {
        this.e.m(i, tzbVar, j);
        if (Objects.equals(tzbVar.a, this.f)) {
            tzbVar.a = tzb.p;
        }
        return tzbVar;
    }
}

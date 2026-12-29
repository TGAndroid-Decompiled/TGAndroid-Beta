package defpackage;

import j$.util.Objects;
public final class lt6 extends rt4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public lt6(dqe dqeVar, Object obj, Object obj2) {
        super(dqeVar);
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
    public final aqe f(int i, aqe aqeVar, boolean z) {
        this.e.f(i, aqeVar, z);
        if (Objects.equals(aqeVar.b, this.g) && z) {
            aqeVar.b = h;
        }
        return aqeVar;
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
    public final cqe m(int i, cqe cqeVar, long j) {
        this.e.m(i, cqeVar, j);
        if (Objects.equals(cqeVar.a, this.f)) {
            cqeVar.a = cqe.p;
        }
        return cqeVar;
    }
}

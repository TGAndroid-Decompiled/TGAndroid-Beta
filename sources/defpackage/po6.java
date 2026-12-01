package defpackage;

import j$.util.Objects;
public final class po6 extends wq4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public po6(zwb zwbVar, Object obj, Object obj2) {
        super(zwbVar);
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
    public final wwb f(int i, wwb wwbVar, boolean z) {
        this.e.f(i, wwbVar, z);
        if (Objects.equals(wwbVar.b, this.g) && z) {
            wwbVar.b = h;
        }
        return wwbVar;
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
    public final ywb m(int i, ywb ywbVar, long j) {
        this.e.m(i, ywbVar, j);
        if (Objects.equals(ywbVar.a, this.f)) {
            ywbVar.a = ywb.p;
        }
        return ywbVar;
    }
}

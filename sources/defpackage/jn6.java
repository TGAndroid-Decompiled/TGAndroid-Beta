package defpackage;

import j$.util.Objects;
public final class jn6 extends aq4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public jn6(cvb cvbVar, Object obj, Object obj2) {
        super(cvbVar);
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
    public final zub f(int i, zub zubVar, boolean z) {
        this.e.f(i, zubVar, z);
        if (Objects.equals(zubVar.b, this.g) && z) {
            zubVar.b = h;
        }
        return zubVar;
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
    public final bvb m(int i, bvb bvbVar, long j) {
        this.e.m(i, bvbVar, j);
        if (Objects.equals(bvbVar.a, this.f)) {
            bvbVar.a = bvb.p;
        }
        return bvbVar;
    }
}

package defpackage;

import j$.util.Objects;
public final class qo6 extends xq4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public qo6(cxb cxbVar, Object obj, Object obj2) {
        super(cxbVar);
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
    public final zwb f(int i, zwb zwbVar, boolean z) {
        this.e.f(i, zwbVar, z);
        if (Objects.equals(zwbVar.b, this.g) && z) {
            zwbVar.b = h;
        }
        return zwbVar;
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
    public final bxb m(int i, bxb bxbVar, long j) {
        this.e.m(i, bxbVar, j);
        if (Objects.equals(bxbVar.a, this.f)) {
            bxbVar.a = bxb.p;
        }
        return bxbVar;
    }
}

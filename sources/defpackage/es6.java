package defpackage;

import j$.util.Objects;
public final class es6 extends qt4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public es6(cne cneVar, Object obj, Object obj2) {
        super(cneVar);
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
    public final zme f(int i, zme zmeVar, boolean z) {
        this.e.f(i, zmeVar, z);
        if (Objects.equals(zmeVar.b, this.g) && z) {
            zmeVar.b = h;
        }
        return zmeVar;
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
    public final bne m(int i, bne bneVar, long j) {
        this.e.m(i, bneVar, j);
        if (Objects.equals(bneVar.a, this.f)) {
            bneVar.a = bne.p;
        }
        return bneVar;
    }
}

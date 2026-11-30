package defpackage;

import j$.util.Objects;
public final class pm6 extends vp4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public pm6(qub qubVar, Object obj, Object obj2) {
        super(qubVar);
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
    public final nub f(int i, nub nubVar, boolean z) {
        this.e.f(i, nubVar, z);
        if (Objects.equals(nubVar.b, this.g) && z) {
            nubVar.b = h;
        }
        return nubVar;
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
    public final pub m(int i, pub pubVar, long j) {
        this.e.m(i, pubVar, j);
        if (Objects.equals(pubVar.a, this.f)) {
            pubVar.a = pub.p;
        }
        return pubVar;
    }
}

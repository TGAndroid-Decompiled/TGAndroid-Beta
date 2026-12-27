package defpackage;

import j$.util.Objects;
public final class cz6 extends px4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public cz6(awd awdVar, Object obj, Object obj2) {
        super(awdVar);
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
    public final xvd f(int i, xvd xvdVar, boolean z) {
        this.e.f(i, xvdVar, z);
        if (Objects.equals(xvdVar.b, this.g) && z) {
            xvdVar.b = h;
        }
        return xvdVar;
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
    public final zvd m(int i, zvd zvdVar, long j) {
        this.e.m(i, zvdVar, j);
        if (Objects.equals(zvdVar.a, this.f)) {
            zvdVar.a = zvd.p;
        }
        return zvdVar;
    }
}

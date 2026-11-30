package defpackage;

import j$.util.Objects;
public final class sn6 extends aq4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public sn6(xvb xvbVar, Object obj, Object obj2) {
        super(xvbVar);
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
    public final uvb f(int i, uvb uvbVar, boolean z) {
        this.e.f(i, uvbVar, z);
        if (Objects.equals(uvbVar.b, this.g) && z) {
            uvbVar.b = h;
        }
        return uvbVar;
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
    public final wvb m(int i, wvb wvbVar, long j) {
        this.e.m(i, wvbVar, j);
        if (Objects.equals(wvbVar.a, this.f)) {
            wvbVar.a = wvb.p;
        }
        return wvbVar;
    }
}

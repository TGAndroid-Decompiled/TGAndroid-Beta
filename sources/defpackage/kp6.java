package defpackage;

import j$.util.Objects;
public final class kp6 extends rr4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public kp6(wxb wxbVar, Object obj, Object obj2) {
        super(wxbVar);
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
    public final txb f(int i, txb txbVar, boolean z) {
        this.e.f(i, txbVar, z);
        if (Objects.equals(txbVar.b, this.g) && z) {
            txbVar.b = h;
        }
        return txbVar;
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
    public final vxb m(int i, vxb vxbVar, long j) {
        this.e.m(i, vxbVar, j);
        if (Objects.equals(vxbVar.a, this.f)) {
            vxbVar.a = vxb.p;
        }
        return vxbVar;
    }
}

package defpackage;

import j$.util.Objects;
public final class jp6 extends qr4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public jp6(xxb xxbVar, Object obj, Object obj2) {
        super(xxbVar);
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
    public final uxb f(int i, uxb uxbVar, boolean z) {
        this.e.f(i, uxbVar, z);
        if (Objects.equals(uxbVar.b, this.g) && z) {
            uxbVar.b = h;
        }
        return uxbVar;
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
    public final wxb m(int i, wxb wxbVar, long j) {
        this.e.m(i, wxbVar, j);
        if (Objects.equals(wxbVar.a, this.f)) {
            wxbVar.a = wxb.p;
        }
        return wxbVar;
    }
}

package defpackage;

import j$.util.Objects;
public final class hv5 extends ou5 {
    @Override
    public final pu5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final iv5 g() {
        int i = this.b;
        if (i != 0) {
            Object[] objArr = this.a;
            if (i != 1) {
                iv5 p = iv5.p(i, objArr);
                this.b = p.size();
                this.c = true;
                return p;
            }
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            int i2 = iv5.c;
            return new cwa(obj);
        }
        int i3 = iv5.c;
        return mi9.s;
    }
}

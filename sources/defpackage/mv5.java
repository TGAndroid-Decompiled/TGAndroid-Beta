package defpackage;

import j$.util.Objects;
public final class mv5 extends tu5 {
    @Override
    public final uu5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final nv5 g() {
        int i = this.b;
        if (i != 0) {
            Object[] objArr = this.a;
            if (i != 1) {
                nv5 p = nv5.p(i, objArr);
                this.b = p.size();
                this.c = true;
                return p;
            }
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            int i2 = nv5.c;
            return new iwa(obj);
        }
        int i3 = nv5.c;
        return si9.s;
    }
}

package defpackage;

import j$.util.Objects;
public final class ct5 extends js5 {
    @Override
    public final ks5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final dt5 g() {
        int i = this.b;
        if (i != 0) {
            Object[] objArr = this.a;
            if (i != 1) {
                dt5 p = dt5.p(i, objArr);
                this.b = p.size();
                this.c = true;
                return p;
            }
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            int i2 = dt5.c;
            return new qta(obj);
        }
        int i3 = dt5.c;
        return fg9.s;
    }
}

package defpackage;

import j$.util.Objects;
public final class as5 extends hr5 {
    @Override
    public final ir5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final bs5 g() {
        int i = this.b;
        if (i != 0) {
            Object[] objArr = this.a;
            if (i != 1) {
                bs5 p = bs5.p(i, objArr);
                this.b = p.size();
                this.c = true;
                return p;
            }
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            int i2 = bs5.c;
            return new nra(obj);
        }
        int i3 = bs5.c;
        return je9.s;
    }
}

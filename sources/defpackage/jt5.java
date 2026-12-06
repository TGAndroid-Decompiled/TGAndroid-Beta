package defpackage;

import j$.util.Objects;
public final class jt5 extends qs5 {
    @Override
    public final rs5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final kt5 g() {
        int i = this.b;
        if (i != 0) {
            Object[] objArr = this.a;
            if (i != 1) {
                kt5 p = kt5.p(i, objArr);
                this.b = p.size();
                this.c = true;
                return p;
            }
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            int i2 = kt5.c;
            return new dua(obj);
        }
        int i3 = kt5.c;
        return pg9.s;
    }
}

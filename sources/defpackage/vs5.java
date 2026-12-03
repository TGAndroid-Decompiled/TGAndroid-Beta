package defpackage;

import j$.util.Objects;
public final class vs5 extends cs5 {
    @Override
    public final ds5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final ws5 g() {
        int i = this.b;
        if (i != 0) {
            Object[] objArr = this.a;
            if (i != 1) {
                ws5 p = ws5.p(i, objArr);
                this.b = p.size();
                this.c = true;
                return p;
            }
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            int i2 = ws5.c;
            return new esa(obj);
        }
        int i3 = ws5.c;
        return af9.s;
    }
}

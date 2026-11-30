package defpackage;

import j$.util.Objects;
public final class dr5 extends kq5 {
    @Override
    public final lq5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final er5 g() {
        int i = this.b;
        if (i != 0) {
            Object[] objArr = this.a;
            if (i != 1) {
                er5 p = er5.p(i, objArr);
                this.b = p.size();
                this.c = true;
                return p;
            }
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            int i2 = er5.c;
            return new hqa(obj);
        }
        int i3 = er5.c;
        return fd9.s;
    }
}

package defpackage;

import j$.util.Objects;
public final class us5 extends bs5 {
    @Override
    public final cs5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final vs5 g() {
        int i = this.b;
        if (i != 0) {
            Object[] objArr = this.a;
            if (i != 1) {
                vs5 p = vs5.p(i, objArr);
                this.b = p.size();
                this.c = true;
                return p;
            }
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            int i2 = vs5.c;
            return new esa(obj);
        }
        int i3 = vs5.c;
        return af9.s;
    }
}

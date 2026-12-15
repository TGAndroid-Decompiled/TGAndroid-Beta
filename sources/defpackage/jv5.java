package defpackage;

import j$.util.Objects;
public final class jv5 extends qu5 {
    @Override
    public final ru5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final kv5 g() {
        int i = this.b;
        if (i != 0) {
            Object[] objArr = this.a;
            if (i != 1) {
                kv5 p = kv5.p(i, objArr);
                this.b = p.size();
                this.c = true;
                return p;
            }
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            int i2 = kv5.c;
            return new fwa(obj);
        }
        int i3 = kv5.c;
        return pi9.s;
    }
}

package defpackage;

import j$.util.Objects;
public final class kv5 extends ru5 {
    @Override
    public final su5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final lv5 g() {
        int i = this.b;
        if (i != 0) {
            Object[] objArr = this.a;
            if (i != 1) {
                lv5 p = lv5.p(i, objArr);
                this.b = p.size();
                this.c = true;
                return p;
            }
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            int i2 = lv5.c;
            return new gwa(obj);
        }
        int i3 = lv5.c;
        return qi9.s;
    }
}

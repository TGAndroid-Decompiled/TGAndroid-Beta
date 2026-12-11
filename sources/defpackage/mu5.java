package defpackage;

import j$.util.Objects;
public final class mu5 extends tt5 {
    @Override
    public final ut5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final nu5 g() {
        int i = this.b;
        if (i != 0) {
            Object[] objArr = this.a;
            if (i != 1) {
                nu5 p = nu5.p(i, objArr);
                this.b = p.size();
                this.c = true;
                return p;
            }
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            int i2 = nu5.c;
            return new uua(obj);
        }
        int i3 = nu5.c;
        return kh9.s;
    }
}

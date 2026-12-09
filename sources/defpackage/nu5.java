package defpackage;

import j$.util.Objects;
public final class nu5 extends ut5 {
    @Override
    public final vt5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final ou5 g() {
        int i = this.b;
        if (i != 0) {
            Object[] objArr = this.a;
            if (i != 1) {
                ou5 p = ou5.p(i, objArr);
                this.b = p.size();
                this.c = true;
                return p;
            }
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            int i2 = ou5.c;
            return new ava(obj);
        }
        int i3 = ou5.c;
        return th9.s;
    }
}

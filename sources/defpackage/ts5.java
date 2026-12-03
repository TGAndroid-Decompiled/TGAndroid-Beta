package defpackage;

import j$.util.Objects;
public final class ts5 extends as5 {
    @Override
    public final bs5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final us5 g() {
        int i = this.b;
        if (i != 0) {
            Object[] objArr = this.a;
            if (i != 1) {
                us5 p = us5.p(i, objArr);
                this.b = p.size();
                this.c = true;
                return p;
            }
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            int i2 = us5.c;
            return new dsa(obj);
        }
        int i3 = us5.c;
        return ze9.s;
    }
}

package defpackage;

import j$.util.Objects;
public final class vq5 extends cq5 {
    @Override
    public final dq5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final wq5 g() {
        int i = this.b;
        if (i != 0) {
            Object[] objArr = this.a;
            if (i != 1) {
                wq5 p = wq5.p(i, objArr);
                this.b = p.size();
                this.c = true;
                return p;
            }
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            int i2 = wq5.c;
            return new ipa(obj);
        }
        int i3 = wq5.c;
        return ic9.s;
    }
}

package defpackage;

import j$.util.Objects;
import java.util.Collection;
public final class e16 extends m06 {
    @Override
    public final n06 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final void g(Collection collection) {
        collection.getClass();
        d(collection);
    }

    public final f16 h() {
        int i = this.b;
        if (i != 0) {
            Object[] objArr = this.a;
            if (i != 1) {
                f16 p = f16.p(i, objArr);
                this.b = p.size();
                this.c = true;
                return p;
            }
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            int i2 = f16.c;
            return new t5b(obj);
        }
        int i3 = f16.c;
        return ar9.s;
    }
}

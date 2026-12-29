package defpackage;

import j$.util.Objects;
import java.util.Collection;
public final class qv5 extends yu5 {
    @Override
    public final zu5 a(Object obj) {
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

    public final rv5 h() {
        int i = this.b;
        if (i != 0) {
            Object[] objArr = this.a;
            if (i != 1) {
                rv5 p = rv5.p(i, objArr);
                this.b = p.size();
                this.c = true;
                return p;
            }
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            int i2 = rv5.c;
            return new mwa(obj);
        }
        int i3 = rv5.c;
        return nj9.s;
    }
}

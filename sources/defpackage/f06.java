package defpackage;

import j$.util.Objects;
import java.util.Collection;
public final class f06 extends nz5 {
    @Override
    public final oz5 a(Object obj) {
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

    public final g06 h() {
        int i = this.b;
        if (i != 0) {
            Object[] objArr = this.a;
            if (i != 1) {
                g06 p = g06.p(i, objArr);
                this.b = p.size();
                this.c = true;
                return p;
            }
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            int i2 = g06.c;
            return new e4b(obj);
        }
        int i3 = g06.c;
        return op9.s;
    }
}

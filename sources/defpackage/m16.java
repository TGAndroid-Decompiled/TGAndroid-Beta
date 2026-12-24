package defpackage;

import j$.util.Objects;
import java.util.Collection;
public final class m16 extends u06 {
    @Override
    public final v06 a(Object obj) {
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

    public final n16 h() {
        int i = this.b;
        if (i != 0) {
            Object[] objArr = this.a;
            if (i != 1) {
                n16 p = n16.p(i, objArr);
                this.b = p.size();
                this.c = true;
                return p;
            }
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            int i2 = n16.c;
            return new a6b(obj);
        }
        int i3 = n16.c;
        return gr9.s;
    }
}

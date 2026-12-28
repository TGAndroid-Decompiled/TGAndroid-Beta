package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class ph9 extends dv5 {
    public final qh9 c;

    public ph9(qh9 qh9Var) {
        this.c = qh9Var;
    }

    @Override
    public final Object get(int i) {
        qh9 qh9Var = this.c;
        evh.j(i, qh9Var.h);
        Object[] objArr = qh9Var.e;
        int i2 = i << 1;
        boolean z = qh9Var.f;
        Object obj = objArr[i2 + (z ? 1 : 0)];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + (!z ? 1 : 0)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override
    public final boolean m() {
        return true;
    }

    @Override
    public final int size() {
        return this.c.h;
    }
}

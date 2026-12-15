package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class gi9 extends wu5 {
    public final hi9 c;

    public gi9(hi9 hi9Var) {
        this.c = hi9Var;
    }

    @Override
    public final Object get(int i) {
        hi9 hi9Var = this.c;
        a7f.j(i, hi9Var.h);
        Object[] objArr = hi9Var.e;
        int i2 = i << 1;
        boolean z = hi9Var.f;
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

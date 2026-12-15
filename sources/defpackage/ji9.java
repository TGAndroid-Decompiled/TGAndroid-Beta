package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class ji9 extends yu5 {
    public final ki9 c;

    public ji9(ki9 ki9Var) {
        this.c = ki9Var;
    }

    @Override
    public final Object get(int i) {
        ki9 ki9Var = this.c;
        k7f.j(i, ki9Var.h);
        Object[] objArr = ki9Var.e;
        int i2 = i << 1;
        boolean z = ki9Var.f;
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

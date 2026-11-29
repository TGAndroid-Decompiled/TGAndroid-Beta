package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class cc9 extends kq5 {
    public final dc9 c;

    public cc9(dc9 dc9Var) {
        this.c = dc9Var;
    }

    @Override
    public final Object get(int i) {
        dc9 dc9Var = this.c;
        kze.j(i, dc9Var.h);
        Object[] objArr = dc9Var.e;
        int i2 = i << 1;
        boolean z = dc9Var.f;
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

package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class mi9 extends bv5 {
    public final ni9 c;

    public mi9(ni9 ni9Var) {
        this.c = ni9Var;
    }

    @Override
    public final Object get(int i) {
        ni9 ni9Var = this.c;
        o7f.j(i, ni9Var.h);
        Object[] objArr = ni9Var.e;
        int i2 = i << 1;
        boolean z = ni9Var.f;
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

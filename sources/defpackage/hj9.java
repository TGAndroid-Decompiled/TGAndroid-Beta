package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class hj9 extends fv5 {
    public final ij9 c;

    public hj9(ij9 ij9Var) {
        this.c = ij9Var;
    }

    @Override
    public final Object get(int i) {
        ij9 ij9Var = this.c;
        wyh.j(i, ij9Var.h);
        Object[] objArr = ij9Var.e;
        int i2 = i << 1;
        boolean z = ij9Var.f;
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

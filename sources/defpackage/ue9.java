package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class ue9 extends ks5 {
    public final ve9 c;

    public ue9(ve9 ve9Var) {
        this.c = ve9Var;
    }

    @Override
    public final Object get(int i) {
        ve9 ve9Var = this.c;
        v2f.j(i, ve9Var.h);
        Object[] objArr = ve9Var.e;
        int i2 = i << 1;
        boolean z = ve9Var.f;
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

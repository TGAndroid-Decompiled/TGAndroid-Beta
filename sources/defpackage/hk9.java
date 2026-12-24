package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class hk9 extends lv5 {
    public final ik9 c;

    public hk9(ik9 ik9Var) {
        this.c = ik9Var;
    }

    @Override
    public final Object get(int i) {
        ik9 ik9Var = this.c;
        uaf.j(i, ik9Var.h);
        Object[] objArr = ik9Var.e;
        int i2 = i << 1;
        boolean z = ik9Var.f;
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

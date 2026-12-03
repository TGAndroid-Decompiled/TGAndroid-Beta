package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class te9 extends is5 {
    public final ue9 c;

    public te9(ue9 ue9Var) {
        this.c = ue9Var;
    }

    @Override
    public final Object get(int i) {
        ue9 ue9Var = this.c;
        v2f.j(i, ue9Var.h);
        Object[] objArr = ue9Var.e;
        int i2 = i << 1;
        boolean z = ue9Var.f;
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

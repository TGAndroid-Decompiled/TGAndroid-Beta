package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class ar9 extends b16 {
    public final br9 c;

    public ar9(br9 br9Var) {
        this.c = br9Var;
    }

    @Override
    public final Object get(int i) {
        br9 br9Var = this.c;
        alf.j(i, br9Var.h);
        Object[] objArr = br9Var.e;
        int i2 = i << 1;
        boolean z = br9Var.f;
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

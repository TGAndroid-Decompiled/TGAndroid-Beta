package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class de9 extends pr5 {
    public final ee9 c;

    public de9(ee9 ee9Var) {
        this.c = ee9Var;
    }

    @Override
    public final Object get(int i) {
        ee9 ee9Var = this.c;
        x1f.j(i, ee9Var.h);
        Object[] objArr = ee9Var.e;
        int i2 = i << 1;
        boolean z = ee9Var.f;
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

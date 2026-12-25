package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class aq9 extends x06 {
    public final bq9 c;

    public aq9(bq9 bq9Var) {
        this.c = bq9Var;
    }

    @Override
    public final Object get(int i) {
        bq9 bq9Var = this.c;
        tjf.j(i, bq9Var.h);
        Object[] objArr = bq9Var.e;
        int i2 = i << 1;
        boolean z = bq9Var.f;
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

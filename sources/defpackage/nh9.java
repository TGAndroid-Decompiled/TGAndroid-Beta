package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class nh9 extends cu5 {
    public final oh9 c;

    public nh9(oh9 oh9Var) {
        this.c = oh9Var;
    }

    @Override
    public final Object get(int i) {
        oh9 oh9Var = this.c;
        p5f.j(i, oh9Var.h);
        Object[] objArr = oh9Var.e;
        int i2 = i << 1;
        boolean z = oh9Var.f;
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

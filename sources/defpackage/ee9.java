package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class ee9 extends or5 {
    public final fe9 c;

    public ee9(fe9 fe9Var) {
        this.c = fe9Var;
    }

    @Override
    public final Object get(int i) {
        fe9 fe9Var = this.c;
        y1f.j(i, fe9Var.h);
        Object[] objArr = fe9Var.e;
        int i2 = i << 1;
        boolean z = fe9Var.f;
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

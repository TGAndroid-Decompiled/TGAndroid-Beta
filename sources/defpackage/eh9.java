package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class eh9 extends bu5 {
    public final fh9 c;

    public eh9(fh9 fh9Var) {
        this.c = fh9Var;
    }

    @Override
    public final Object get(int i) {
        fh9 fh9Var = this.c;
        g5f.j(i, fh9Var.h);
        Object[] objArr = fh9Var.e;
        int i2 = i << 1;
        boolean z = fh9Var.f;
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

package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class ae9 extends or5 {
    public final be9 c;

    public ae9(be9 be9Var) {
        this.c = be9Var;
    }

    @Override
    public final Object get(int i) {
        be9 be9Var = this.c;
        u1f.j(i, be9Var.h);
        Object[] objArr = be9Var.e;
        int i2 = i << 1;
        boolean z = be9Var.f;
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

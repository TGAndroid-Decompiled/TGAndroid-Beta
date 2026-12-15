package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class ki9 extends zu5 {
    public final li9 c;

    public ki9(li9 li9Var) {
        this.c = li9Var;
    }

    @Override
    public final Object get(int i) {
        li9 li9Var = this.c;
        m7f.j(i, li9Var.h);
        Object[] objArr = li9Var.e;
        int i2 = i << 1;
        boolean z = li9Var.f;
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

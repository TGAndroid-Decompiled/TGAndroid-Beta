package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class ip9 extends uz5 {
    public final jp9 c;

    public ip9(jp9 jp9Var) {
        this.c = jp9Var;
    }

    @Override
    public final Object get(int i) {
        jp9 jp9Var = this.c;
        nif.j(i, jp9Var.h);
        Object[] objArr = jp9Var.e;
        int i2 = i << 1;
        boolean z = jp9Var.f;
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

package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class uq9 extends t06 {
    public final vq9 c;

    public uq9(vq9 vq9Var) {
        this.c = vq9Var;
    }

    @Override
    public final Object get(int i) {
        vq9 vq9Var = this.c;
        i4h.j(i, vq9Var.h);
        Object[] objArr = vq9Var.e;
        int i2 = i << 1;
        boolean z = vq9Var.f;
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

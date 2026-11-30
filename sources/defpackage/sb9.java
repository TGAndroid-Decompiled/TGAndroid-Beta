package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class sb9 extends op5 {
    public final tb9 c;

    public sb9(tb9 tb9Var) {
        this.c = tb9Var;
    }

    @Override
    public final Object get(int i) {
        tb9 tb9Var = this.c;
        yye.j(i, tb9Var.h);
        Object[] objArr = tb9Var.e;
        int i2 = i << 1;
        boolean z = tb9Var.f;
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

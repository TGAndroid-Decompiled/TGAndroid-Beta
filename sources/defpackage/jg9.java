package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class jg9 extends ys5 {
    public final kg9 c;

    public jg9(kg9 kg9Var) {
        this.c = kg9Var;
    }

    @Override
    public final Object get(int i) {
        kg9 kg9Var = this.c;
        u4f.j(i, kg9Var.h);
        Object[] objArr = kg9Var.e;
        int i2 = i << 1;
        boolean z = kg9Var.f;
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

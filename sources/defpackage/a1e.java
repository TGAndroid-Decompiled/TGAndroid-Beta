package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class a1e extends jyd {
    public final h1e c;

    public a1e(h1e h1eVar) {
        this.c = h1eVar;
    }

    @Override
    public final Object get(int i) {
        h1e h1eVar = this.c;
        pjf.a(i, h1eVar.e);
        Object[] objArr = h1eVar.d;
        int i2 = i << 1;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override
    public final boolean l() {
        return true;
    }

    @Override
    public final int size() {
        return this.c.e;
    }
}

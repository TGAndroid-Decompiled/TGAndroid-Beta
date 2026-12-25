package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class c9e extends m6e {
    public final j9e c;

    public c9e(j9e j9eVar) {
        this.c = j9eVar;
    }

    @Override
    public final Object get(int i) {
        j9e j9eVar = this.c;
        hsf.a(i, j9eVar.e);
        Object[] objArr = j9eVar.d;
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

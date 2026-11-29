package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class upd extends end {
    public final bqd c;

    public upd(bqd bqdVar) {
        this.c = bqdVar;
    }

    @Override
    public final Object get(int i) {
        bqd bqdVar = this.c;
        v7f.a(i, bqdVar.e);
        Object[] objArr = bqdVar.d;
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

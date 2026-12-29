package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class ung extends elg {
    public final bog c;

    public ung(bog bogVar) {
        this.c = bogVar;
    }

    @Override
    public final Object get(int i) {
        bog bogVar = this.c;
        l7i.a(i, bogVar.e);
        Object[] objArr = bogVar.d;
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

package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class ard extends kod {
    public final hrd c;

    public ard(hrd hrdVar) {
        this.c = hrdVar;
    }

    @Override
    public final Object get(int i) {
        hrd hrdVar = this.c;
        n9f.a(i, hrdVar.e);
        Object[] objArr = hrdVar.d;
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

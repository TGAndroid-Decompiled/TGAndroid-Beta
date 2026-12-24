package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class lae extends v7e {
    public final sae c;

    public lae(sae saeVar) {
        this.c = saeVar;
    }

    @Override
    public final Object get(int i) {
        sae saeVar = this.c;
        otf.a(i, saeVar.e);
        Object[] objArr = saeVar.d;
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

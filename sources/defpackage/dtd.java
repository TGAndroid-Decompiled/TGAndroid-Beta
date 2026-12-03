package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class dtd extends oqd {
    public final ktd c;

    public dtd(ktd ktdVar) {
        this.c = ktdVar;
    }

    @Override
    public final Object get(int i) {
        ktd ktdVar = this.c;
        qbf.a(i, ktdVar.e);
        Object[] objArr = ktdVar.d;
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

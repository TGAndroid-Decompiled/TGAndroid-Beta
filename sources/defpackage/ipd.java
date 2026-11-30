package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class ipd extends smd {
    public final ppd c;

    public ipd(ppd ppdVar) {
        this.c = ppdVar;
    }

    @Override
    public final Object get(int i) {
        ppd ppdVar = this.c;
        j7f.a(i, ppdVar.e);
        Object[] objArr = ppdVar.d;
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

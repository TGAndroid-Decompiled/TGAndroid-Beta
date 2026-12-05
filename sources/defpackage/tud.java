package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
public final class tud extends esd {
    public final avd c;

    public tud(avd avdVar) {
        this.c = avdVar;
    }

    @Override
    public final Object get(int i) {
        avd avdVar = this.c;
        jdf.a(i, avdVar.e);
        Object[] objArr = avdVar.d;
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

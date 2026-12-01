package defpackage;

import java.util.AbstractMap;
public final class ufe extends aee {
    public final age r;

    public ufe(age ageVar) {
        super((byte) 5);
        this.r = ageVar;
    }

    @Override
    public final Object get(int i) {
        age ageVar = this.r;
        zbf.a(i, ageVar.x);
        Object[] objArr = ageVar.w;
        int i2 = i << 1;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override
    public final int size() {
        return this.r.x;
    }
}

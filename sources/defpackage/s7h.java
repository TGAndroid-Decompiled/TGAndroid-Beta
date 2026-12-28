package defpackage;

import java.util.AbstractMap;
public final class s7h extends y5h {
    public final y7h r;

    public s7h(y7h y7hVar) {
        super((byte) 5);
        this.r = y7hVar;
    }

    @Override
    public final Object get(int i) {
        y7h y7hVar = this.r;
        t5i.a(i, y7hVar.x);
        Object[] objArr = y7hVar.w;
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

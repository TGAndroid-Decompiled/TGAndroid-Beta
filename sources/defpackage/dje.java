package defpackage;

import java.util.AbstractMap;
public final class dje extends jhe {
    public final jje r;

    public dje(jje jjeVar) {
        super((byte) 5);
        this.r = jjeVar;
    }

    @Override
    public final Object get(int i) {
        jje jjeVar = this.r;
        lff.a(i, jjeVar.x);
        Object[] objArr = jjeVar.w;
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

package defpackage;

import java.util.AbstractMap;
public final class mbh extends s9h {
    public final sbh r;

    public mbh(sbh sbhVar) {
        super((byte) 5);
        this.r = sbhVar;
    }

    @Override
    public final Object get(int i) {
        sbh sbhVar = this.r;
        f9i.a(i, sbhVar.x);
        Object[] objArr = sbhVar.w;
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

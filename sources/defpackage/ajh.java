package defpackage;

import java.util.AbstractMap;
public final class ajh extends ghh {
    public final gjh r;

    public ajh(gjh gjhVar) {
        super((byte) 5);
        this.r = gjhVar;
    }

    @Override
    public final Object get(int i) {
        gjh gjhVar = this.r;
        vji.a(i, gjhVar.x);
        Object[] objArr = gjhVar.w;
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

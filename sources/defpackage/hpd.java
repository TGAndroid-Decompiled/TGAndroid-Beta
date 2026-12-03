package defpackage;

import java.util.AbstractMap;
public final class hpd extends lld {
    public final mpd h;

    public hpd(mpd mpdVar) {
        super((byte) 0);
        this.h = mpdVar;
    }

    @Override
    public final Object get(int i) {
        mpd mpdVar = this.h;
        zdf.a(i, mpdVar.r ? 1 : 0);
        Object[] objArr = mpdVar.n;
        int i2 = i << 1;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override
    public final int size() {
        return this.h.r ? 1 : 0;
    }
}

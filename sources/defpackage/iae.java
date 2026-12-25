package defpackage;

import java.util.AbstractMap;
public final class iae extends f9e {
    public final oae r;

    public iae(oae oaeVar) {
        super((byte) 4);
        this.r = oaeVar;
    }

    @Override
    public final Object get(int i) {
        wae waeVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(waeVar.c.x.get(i), waeVar.d.get(i));
    }

    @Override
    public final int size() {
        return this.r.s.d.size();
    }
}

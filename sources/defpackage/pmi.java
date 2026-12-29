package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class pmi extends nii {
    public final transient idg h;
    public final transient Object[] n;
    public final transient boolean r;

    public pmi(idg idgVar, Object[] objArr) {
        super((byte) 2);
        this.h = idgVar;
        this.n = objArr;
        this.r = true;
    }

    @Override
    public final int c(Object[] objArr) {
        zci zciVar = this.f;
        if (zciVar == null) {
            zciVar = new dmi(this);
            this.f = zciVar;
        }
        return zciVar.c(objArr);
    }

    @Override
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.h.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        zci zciVar = this.f;
        if (zciVar == null) {
            zciVar = new dmi(this);
            this.f = zciVar;
        }
        return zciVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}

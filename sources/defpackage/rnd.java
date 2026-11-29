package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class rnd extends cld {
    public final transient hfd h;
    public final transient Object[] n;
    public final transient boolean r;

    public rnd(hfd hfdVar, Object[] objArr) {
        super((byte) 1);
        this.h = hfdVar;
        this.n = objArr;
        this.r = true;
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
    public final int h(Object[] objArr) {
        pkd pkdVar = this.f;
        if (pkdVar == null) {
            pkdVar = new mnd(this);
            this.f = pkdVar;
        }
        return pkdVar.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        pkd pkdVar = this.f;
        if (pkdVar == null) {
            pkdVar = new mnd(this);
            this.f = pkdVar;
        }
        return pkdVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}

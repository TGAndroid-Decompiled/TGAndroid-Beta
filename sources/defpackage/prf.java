package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class prf extends apf {
    public final transient hjf h;
    public final transient Object[] n;
    public final transient boolean r;

    public prf(hjf hjfVar, Object[] objArr) {
        super((byte) 1);
        this.h = hjfVar;
        this.n = objArr;
        this.r = true;
    }

    @Override
    public final int c(Object[] objArr) {
        lof lofVar = this.f;
        if (lofVar == null) {
            lofVar = new krf(this);
            this.f = lofVar;
        }
        return lofVar.c(objArr);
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
        lof lofVar = this.f;
        if (lofVar == null) {
            lofVar = new krf(this);
            this.f = lofVar;
        }
        return lofVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}

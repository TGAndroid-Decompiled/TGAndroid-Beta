package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class ind extends dkd {
    public final transient ngd h;
    public final transient Object[] n;
    public final transient boolean r;

    public ind(ngd ngdVar, Object[] objArr) {
        super((byte) 0);
        this.h = ngdVar;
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
        ijd ijdVar = this.f;
        if (ijdVar == null) {
            ijdVar = new dnd(this);
            this.f = ijdVar;
        }
        return ijdVar.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        ijd ijdVar = this.f;
        if (ijdVar == null) {
            ijdVar = new dnd(this);
            this.f = ijdVar;
        }
        return ijdVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}

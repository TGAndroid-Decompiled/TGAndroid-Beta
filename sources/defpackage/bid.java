package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class bid extends guf {
    public final transient ekd h;
    public final transient Object[] n;
    public final transient boolean r;

    public bid(ekd ekdVar, Object[] objArr) {
        super((byte) 3);
        this.h = ekdVar;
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
        return l().h(objArr);
    }

    @Override
    public final Iterator iterator() {
        return l().listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}

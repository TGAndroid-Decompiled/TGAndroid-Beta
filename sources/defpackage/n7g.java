package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class n7g extends jji {
    public final transient o9g h;
    public final transient Object[] n;
    public final transient boolean r;

    public n7g(o9g o9gVar, Object[] objArr) {
        super((byte) 3);
        this.h = o9gVar;
        this.n = objArr;
        this.r = true;
    }

    @Override
    public final int c(Object[] objArr) {
        return l().c(objArr);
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
        return l().listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}

package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class ayd extends v9g {
    public final transient a0e h;
    public final transient Object[] n;
    public final transient boolean r;

    public ayd(a0e a0eVar, Object[] objArr) {
        super((byte) 3);
        this.h = a0eVar;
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

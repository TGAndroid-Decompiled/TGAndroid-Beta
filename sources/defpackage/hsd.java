package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class hsd extends dqd {
    public final transient nhd c;
    public final transient Object[] d;
    public final transient int e;

    public hsd(nhd nhdVar, Object[] objArr, int i) {
        this.c = nhdVar;
        this.d = objArr;
        this.e = i;
    }

    @Override
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final int h(Object[] objArr) {
        return k().h(objArr);
    }

    @Override
    public final Iterator iterator() {
        return k().listIterator(0);
    }

    @Override
    public final lpd n() {
        return new asd(this);
    }

    @Override
    public final int size() {
        return this.e;
    }
}

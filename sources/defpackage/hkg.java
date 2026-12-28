package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class hkg extends dig {
    public final transient o9g c;
    public final transient Object[] d;
    public final transient int e;

    public hkg(o9g o9gVar, Object[] objArr, int i) {
        this.c = o9gVar;
        this.d = objArr;
        this.e = i;
    }

    @Override
    public final int c(Object[] objArr) {
        return k().c(objArr);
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
    public final Iterator iterator() {
        return k().listIterator(0);
    }

    @Override
    public final khg n() {
        return new akg(this);
    }

    @Override
    public final int size() {
        return this.e;
    }
}

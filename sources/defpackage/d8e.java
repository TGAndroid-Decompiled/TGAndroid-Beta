package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class d8e extends z5e {
    public final transient mxd c;
    public final transient Object[] d;
    public final transient int e;

    public d8e(mxd mxdVar, Object[] objArr, int i) {
        this.c = mxdVar;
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
    public final int f(Object[] objArr) {
        return k().f(objArr);
    }

    @Override
    public final Iterator iterator() {
        return k().listIterator(0);
    }

    @Override
    public final g5e n() {
        return new w7e(this);
    }

    @Override
    public final int size() {
        return this.e;
    }
}

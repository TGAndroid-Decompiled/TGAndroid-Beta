package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class ltd extends hrd {
    public final transient qid c;
    public final transient Object[] d;
    public final transient int e;

    public ltd(qid qidVar, Object[] objArr, int i) {
        this.c = qidVar;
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
    public final pqd n() {
        return new etd(this);
    }

    @Override
    public final int size() {
        return this.e;
    }
}

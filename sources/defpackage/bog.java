package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class bog extends xlg {
    public final transient idg c;
    public final transient Object[] d;
    public final transient int e;

    public bog(idg idgVar, Object[] objArr, int i) {
        this.c = idgVar;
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
    public final elg n() {
        return new ung(this);
    }

    @Override
    public final int size() {
        return this.e;
    }
}

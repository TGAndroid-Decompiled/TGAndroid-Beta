package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class h1e extends czd {
    public final transient kqd c;
    public final transient Object[] d;
    public final transient int e;

    public h1e(kqd kqdVar, Object[] objArr, int i) {
        this.c = kqdVar;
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
    public final jyd n() {
        return new a1e(this);
    }

    @Override
    public final int size() {
        return this.e;
    }
}

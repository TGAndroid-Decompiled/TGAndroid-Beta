package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
public final class uc3 extends use implements Map {
    public final Map b;

    public uc3(Map map) {
        this.b = map;
    }

    @Override
    public final void clear() {
        this.b.clear();
    }

    @Override
    public final boolean containsKey(Object obj) {
        if (obj != null && this.b.containsKey(obj)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean containsValue(Object obj) {
        x7c x7cVar = new x7c(entrySet().iterator());
        if (obj == null) {
            while (x7cVar.hasNext()) {
                if (x7cVar.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (x7cVar.hasNext()) {
            if (obj.equals(x7cVar.next())) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final Object d() {
        return this.b;
    }

    @Override
    public final Set entrySet() {
        return k4f.b(this.b.entrySet(), new tc3((byte) 0));
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj != null && sye.b(this, obj)) {
            return true;
        }
        return false;
    }

    @Override
    public final Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        return (List) this.b.get(obj);
    }

    @Override
    public final int hashCode() {
        return k4f.c(entrySet());
    }

    @Override
    public final boolean isEmpty() {
        Map map = this.b;
        if (map.isEmpty() || (map.size() == 1 && map.containsKey(null))) {
            return true;
        }
        return false;
    }

    @Override
    public final Set keySet() {
        return k4f.b(this.b.keySet(), new tc3((byte) 1));
    }

    @Override
    public final Object put(Object obj, Object obj2) {
        return this.b.put(obj, obj2);
    }

    @Override
    public final void putAll(Map map) {
        this.b.putAll(map);
    }

    @Override
    public final Object remove(Object obj) {
        return this.b.remove(obj);
    }

    @Override
    public final int size() {
        Map map = this.b;
        return map.size() - (map.containsKey(null) ? 1 : 0);
    }

    @Override
    public final Collection values() {
        return this.b.values();
    }
}

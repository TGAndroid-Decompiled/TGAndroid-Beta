package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
public final class c3 extends lsa {
    public final byte b;
    public final AbstractMap c;

    public c3(AbstractMap abstractMap, byte b) {
        super((byte) 0);
        this.b = b;
        this.c = abstractMap;
    }

    @Override
    public final void clear() {
        g().clear();
    }

    @Override
    public final boolean contains(Object obj) {
        switch (this.b) {
            case 0:
                Set entrySet = ((e3) this.c).d.entrySet();
                entrySet.getClass();
                try {
                    return entrySet.contains(obj);
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            default:
                return f(obj);
        }
    }

    public final boolean f(Object obj) {
        Object obj2;
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Map g = g();
            g.getClass();
            try {
                obj2 = g.get(key);
            } catch (ClassCastException | NullPointerException unused) {
                obj2 = null;
            }
            if (chf.a(obj2, entry.getValue())) {
                if (obj2 != null || g().containsKey(key)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final Map g() {
        byte b = this.b;
        AbstractMap abstractMap = this.c;
        switch (b) {
            case 0:
                return (e3) abstractMap;
            default:
                return (ix6) abstractMap;
        }
    }

    @Override
    public final boolean isEmpty() {
        return g().isEmpty();
    }

    @Override
    public final Iterator iterator() {
        byte b = this.b;
        AbstractMap abstractMap = this.c;
        switch (b) {
            case 0:
                return new d3((e3) abstractMap);
            default:
                ix6 ix6Var = (ix6) abstractMap;
                Iterator it = ix6Var.a.entrySet().iterator();
                hx6 hx6Var = ix6Var.b;
                hx6Var.getClass();
                return new h66(it, new fx6(hx6Var));
        }
    }

    public final boolean j(Object obj) {
        if (contains(obj) && (obj instanceof Map.Entry)) {
            return g().keySet().remove(((Map.Entry) obj).getKey());
        }
        return false;
    }

    @Override
    public final boolean remove(Object obj) {
        Object obj2;
        switch (this.b) {
            case 0:
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                z2 z2Var = (z2) ((e3) this.c).e;
                Object key = entry.getKey();
                Map map = z2Var.e;
                map.getClass();
                try {
                    obj2 = map.remove(key);
                } catch (ClassCastException | NullPointerException unused) {
                    obj2 = null;
                }
                Collection collection = (Collection) obj2;
                if (collection != null) {
                    int size = collection.size();
                    collection.clear();
                    z2Var.f -= size;
                }
                return true;
            default:
                return j(obj);
        }
    }

    @Override
    public final boolean removeAll(Collection collection) {
        try {
            collection.getClass();
            return super.removeAll(collection);
        } catch (UnsupportedOperationException unused) {
            boolean z = false;
            for (Object obj : collection) {
                z |= this.remove(obj);
            }
            return z;
        }
    }

    @Override
    public final boolean retainAll(Collection collection) {
        try {
            collection.getClass();
            return super.retainAll(collection);
        } catch (UnsupportedOperationException unused) {
            HashSet hashSet = new HashSet(xef.a(collection.size()));
            for (Object obj : collection) {
                if (this.contains(obj) && (obj instanceof Map.Entry)) {
                    hashSet.add(((Map.Entry) obj).getKey());
                }
            }
            return this.g().keySet().retainAll(hashSet);
        }
    }

    @Override
    public final int size() {
        return g().size();
    }
}

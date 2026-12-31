package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
public final class d3 extends vea {
    public final byte b;
    public final AbstractMap c;

    public d3(AbstractMap abstractMap, byte b) {
        super((byte) 0);
        this.b = b;
        this.c = abstractMap;
    }

    public final boolean c(Object obj) {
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
            if (Objects.equals(obj2, entry.getValue())) {
                if (obj2 != null || g().containsKey(key)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void clear() {
        g().clear();
    }

    @Override
    public final boolean contains(Object obj) {
        switch (this.b) {
            case 0:
                Set entrySet = ((f3) this.c).d.entrySet();
                entrySet.getClass();
                try {
                    return entrySet.contains(obj);
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            default:
                return c(obj);
        }
    }

    public final Map g() {
        byte b = this.b;
        AbstractMap abstractMap = this.c;
        switch (b) {
            case 0:
                return (f3) abstractMap;
            default:
                return (yo6) abstractMap;
        }
    }

    public final boolean h(Object obj) {
        if (contains(obj) && (obj instanceof Map.Entry)) {
            return g().keySet().remove(((Map.Entry) obj).getKey());
        }
        return false;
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
                return new e3((f3) abstractMap);
            default:
                yo6 yo6Var = (yo6) abstractMap;
                Iterator it = yo6Var.a.entrySet().iterator();
                q56 q56Var = yo6Var.b;
                q56Var.getClass();
                return new fy5(it, new ot4(q56Var, (byte) 1));
        }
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
                a3 a3Var = (a3) ((f3) this.c).e;
                Object key = entry.getKey();
                Map map = a3Var.e;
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
                    a3Var.f -= size;
                }
                return true;
            default:
                return h(obj);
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
            HashSet hashSet = new HashSet(h3i.a(collection.size()));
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

package defpackage;

import j$.util.Objects;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
public final class r3 extends AbstractCollection {
    public final byte a;
    public final Object b;

    public r3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((s3) obj).b();
                return;
            case 1:
                ((a3) obj).b();
                return;
            case 2:
                ((sp2) obj).clear();
                return;
            case 3:
                ((AbstractMap) obj).clear();
                return;
            case 4:
                ((sp2) obj).clear();
                return;
            case 5:
                ((sp2) obj).clear();
                return;
            case 6:
                ((f3) obj).clear();
                return;
            default:
                ((f3) obj).clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                Collection collection = (Collection) ((s3) obj2).a().get(key);
                if (collection == null || !collection.contains(value)) {
                    return false;
                }
                return true;
            case 1:
                return ((a3) obj2).c(obj);
            case 2:
            case 4:
            case 5:
            default:
                return super.contains(obj);
            case 3:
                return ((AbstractMap) obj2).containsValue(obj);
            case 6:
                return ((f3) obj2).containsValue(obj);
            case 7:
                return ((f3) obj2).containsValue(obj);
        }
    }

    @Override
    public final boolean isEmpty() {
        switch (this.a) {
            case 3:
                return ((AbstractMap) this.b).isEmpty();
            case 4:
            case 5:
            default:
                return super.isEmpty();
            case 6:
                return ((f3) this.b).isEmpty();
            case 7:
                return ((f3) this.b).isEmpty();
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((s3) obj).h();
            case 1:
                return new c3((a3) obj, (byte) 0);
            case 2:
                sp2 sp2Var = (sp2) obj;
                Map d = sp2Var.d();
                if (d != null) {
                    return d.values().iterator();
                }
                return new op2(sp2Var, (byte) 2);
            case 3:
                return new o9f(((AbstractMap) obj).entrySet().iterator());
            case 4:
                sp2 sp2Var2 = (sp2) obj;
                Map m = sp2Var2.m();
                if (m != null) {
                    return m.values().iterator();
                }
                return new ojg(sp2Var2, (byte) 2);
            case 5:
                sp2 sp2Var3 = (sp2) obj;
                Map n = sp2Var3.n();
                if (n != null) {
                    return n.values().iterator();
                }
                return new bmg(sp2Var3, (byte) 2);
            case 6:
                return new vpg(((f3) obj).entrySet().iterator(), (byte) 0);
            default:
                return new vpg(((f3) obj).entrySet().iterator(), (byte) 1);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return ((s3) obj2).k(entry.getKey(), entry.getValue());
            case 3:
                AbstractMap abstractMap = (AbstractMap) obj2;
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused) {
                    for (Map.Entry entry2 : abstractMap.entrySet()) {
                        if (Objects.equals(obj, entry2.getValue())) {
                            abstractMap.remove(entry2.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            case 6:
                f3 f3Var = (f3) obj2;
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused2) {
                    for (Map.Entry entry3 : f3Var.entrySet()) {
                        if (rji.a(obj, entry3.getValue())) {
                            f3Var.remove(entry3.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            case 7:
                f3 f3Var2 = (f3) obj2;
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused3) {
                    for (Map.Entry entry4 : f3Var2.entrySet()) {
                        if (yli.a(obj, entry4.getValue())) {
                            f3Var2.remove(entry4.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            default:
                return super.remove(obj);
        }
    }

    @Override
    public final boolean removeAll(Collection collection) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                AbstractMap abstractMap = (AbstractMap) obj;
                try {
                    collection.getClass();
                    return super.removeAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : abstractMap.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return abstractMap.keySet().removeAll(hashSet);
                }
            case 4:
            case 5:
            default:
                return super.removeAll(collection);
            case 6:
                f3 f3Var = (f3) obj;
                try {
                    if (collection != null) {
                        return super.removeAll(collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused2) {
                    HashSet hashSet2 = new HashSet();
                    for (Map.Entry entry2 : f3Var.entrySet()) {
                        if (collection.contains(entry2.getValue())) {
                            hashSet2.add(entry2.getKey());
                        }
                    }
                    return ((avi) f3Var.e).b().removeAll(hashSet2);
                }
            case 7:
                f3 f3Var2 = (f3) obj;
                try {
                    if (collection != null) {
                        return super.removeAll(collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused3) {
                    HashSet hashSet3 = new HashSet();
                    for (Map.Entry entry3 : f3Var2.entrySet()) {
                        if (collection.contains(entry3.getValue())) {
                            hashSet3.add(entry3.getKey());
                        }
                    }
                    return ((blg) f3Var2.e).b().removeAll(hashSet3);
                }
        }
    }

    @Override
    public final boolean retainAll(Collection collection) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                AbstractMap abstractMap = (AbstractMap) obj;
                try {
                    collection.getClass();
                    return super.retainAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : abstractMap.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return abstractMap.keySet().retainAll(hashSet);
                }
            case 4:
            case 5:
            default:
                return super.retainAll(collection);
            case 6:
                f3 f3Var = (f3) obj;
                try {
                    if (collection != null) {
                        return super.retainAll(collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused2) {
                    HashSet hashSet2 = new HashSet();
                    for (Map.Entry entry2 : f3Var.entrySet()) {
                        if (collection.contains(entry2.getValue())) {
                            hashSet2.add(entry2.getKey());
                        }
                    }
                    return ((avi) f3Var.e).b().retainAll(hashSet2);
                }
            case 7:
                f3 f3Var2 = (f3) obj;
                try {
                    if (collection != null) {
                        return super.retainAll(collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused3) {
                    HashSet hashSet3 = new HashSet();
                    for (Map.Entry entry3 : f3Var2.entrySet()) {
                        if (collection.contains(entry3.getValue())) {
                            hashSet3.add(entry3.getKey());
                        }
                    }
                    return ((blg) f3Var2.e).b().retainAll(hashSet3);
                }
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((s3) obj).l();
            case 1:
                return ((a3) obj).f;
            case 2:
                return ((sp2) obj).size();
            case 3:
                return ((AbstractMap) obj).size();
            case 4:
                return ((sp2) obj).size();
            case 5:
                return ((sp2) obj).size();
            case 6:
                return ((f3) obj).size();
            default:
                return ((f3) obj).size();
        }
    }

    public r3(AbstractMap abstractMap, byte b) {
        this.a = b;
        this.b = abstractMap;
    }
}

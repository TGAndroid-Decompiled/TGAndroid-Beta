package defpackage;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.Set;
public class ela extends AbstractCollection implements Set {
    public final Set a;
    public final ut8 b;

    public ela(Set set, ut8 ut8Var) {
        this.a = set;
        this.b = ut8Var;
    }

    @Override
    public final boolean add(Object obj) {
        wyh.f(this.b.apply(obj));
        return this.a.add(obj);
    }

    @Override
    public final boolean addAll(Collection collection) {
        for (Object obj : collection) {
            wyh.f(this.b.apply(obj));
        }
        return this.a.addAll(collection);
    }

    @Override
    public final void clear() {
        Set set = this.a;
        boolean z = set instanceof RandomAccess;
        ut8 ut8Var = this.b;
        if (z && (set instanceof List)) {
            List list = (List) set;
            ut8Var.getClass();
            int i = 0;
            for (int i2 = 0; i2 < list.size(); i2++) {
                Object obj = list.get(i2);
                if (!ut8Var.apply(obj)) {
                    if (i2 > i) {
                        try {
                            list.set(i, obj);
                        } catch (IllegalArgumentException unused) {
                            gth.d(list, ut8Var, i, i2);
                            return;
                        } catch (UnsupportedOperationException unused2) {
                            gth.d(list, ut8Var, i, i2);
                            return;
                        }
                    }
                    i++;
                }
            }
            list.subList(i, list.size()).clear();
            return;
        }
        Iterator it = set.iterator();
        ut8Var.getClass();
        while (it.hasNext()) {
            if (ut8Var.apply(it.next())) {
                it.remove();
            }
        }
    }

    @Override
    public final boolean contains(Object obj) {
        boolean z;
        Set set = this.a;
        set.getClass();
        try {
            z = set.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            z = false;
        }
        if (!z) {
            return false;
        }
        return this.b.apply(obj);
    }

    @Override
    public final boolean containsAll(Collection collection) {
        for (Object obj : collection) {
            if (!contains(obj)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean equals(Object obj) {
        return b1i.a(this, obj);
    }

    @Override
    public final int hashCode() {
        return b1i.c(this);
    }

    @Override
    public final boolean isEmpty() {
        return !gth.a(this.a, this.b);
    }

    @Override
    public final Iterator iterator() {
        Iterator it = this.a.iterator();
        it.getClass();
        ut8 ut8Var = this.b;
        ut8Var.getClass();
        return new p16(it, ut8Var);
    }

    @Override
    public final boolean remove(Object obj) {
        if (contains(obj) && this.a.remove(obj)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean removeAll(Collection collection) {
        Iterator it = this.a.iterator();
        boolean z = false;
        while (it.hasNext()) {
            Object next = it.next();
            if (this.b.apply(next) && collection.contains(next)) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    @Override
    public final boolean retainAll(Collection collection) {
        Iterator it = this.a.iterator();
        boolean z = false;
        while (it.hasNext()) {
            Object next = it.next();
            if (this.b.apply(next) && !collection.contains(next)) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    @Override
    public final int size() {
        int i = 0;
        for (Object obj : this.a) {
            if (this.b.apply(obj)) {
                i++;
            }
        }
        return i;
    }

    @Override
    public final Object[] toArray() {
        Iterator it = iterator();
        ArrayList arrayList = new ArrayList();
        while (true) {
            p16 p16Var = (p16) it;
            if (p16Var.hasNext()) {
                arrayList.add(p16Var.next());
            } else {
                return arrayList.toArray();
            }
        }
    }

    @Override
    public final Object[] toArray(Object[] objArr) {
        Iterator it = iterator();
        ArrayList arrayList = new ArrayList();
        while (true) {
            p16 p16Var = (p16) it;
            if (p16Var.hasNext()) {
                arrayList.add(p16Var.next());
            } else {
                return arrayList.toArray(objArr);
            }
        }
    }
}

package defpackage;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.Set;
public class aua extends AbstractCollection implements Set {
    public final Set a;
    public final q09 b;

    public aua(Set set, q09 q09Var) {
        this.a = set;
        this.b = q09Var;
    }

    @Override
    public final boolean add(Object obj) {
        alf.f(this.b.apply(obj));
        return this.a.add(obj);
    }

    @Override
    public final boolean addAll(Collection collection) {
        for (Object obj : collection) {
            alf.f(this.b.apply(obj));
        }
        return this.a.addAll(collection);
    }

    @Override
    public final void clear() {
        Set set = this.a;
        boolean z = set instanceof RandomAccess;
        q09 q09Var = this.b;
        if (z && (set instanceof List)) {
            List list = (List) set;
            q09Var.getClass();
            int i = 0;
            for (int i2 = 0; i2 < list.size(); i2++) {
                Object obj = list.get(i2);
                if (!q09Var.apply(obj)) {
                    if (i2 > i) {
                        try {
                            list.set(i, obj);
                        } catch (IllegalArgumentException unused) {
                            xef.d(list, q09Var, i, i2);
                            return;
                        } catch (UnsupportedOperationException unused2) {
                            xef.d(list, q09Var, i, i2);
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
        q09Var.getClass();
        while (it.hasNext()) {
            if (q09Var.apply(it.next())) {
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
        return inf.a(this, obj);
    }

    @Override
    public final int hashCode() {
        return inf.c(this);
    }

    @Override
    public final boolean isEmpty() {
        return !xef.a(this.a, this.b);
    }

    @Override
    public final Iterator iterator() {
        Iterator it = this.a.iterator();
        it.getClass();
        q09 q09Var = this.b;
        q09Var.getClass();
        return new o76(it, q09Var);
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
            o76 o76Var = (o76) it;
            if (o76Var.hasNext()) {
                arrayList.add(o76Var.next());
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
            o76 o76Var = (o76) it;
            if (o76Var.hasNext()) {
                arrayList.add(o76Var.next());
            } else {
                return arrayList.toArray(objArr);
            }
        }
    }
}

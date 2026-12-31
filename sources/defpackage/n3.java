package defpackage;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public class n3 extends AbstractCollection implements List {
    public final byte a = 0;
    public final Object b;
    public Collection c;
    public final Collection d;
    public final AbstractCollection e;
    public final Serializable f;
    public final Serializable h;

    public n3(blg blgVar, Object obj, List list, n3 n3Var) {
        Collection collection;
        this.h = blgVar;
        this.f = blgVar;
        this.b = obj;
        this.c = list;
        this.e = n3Var;
        if (n3Var == null) {
            collection = null;
        } else {
            collection = n3Var.c;
        }
        this.d = collection;
    }

    @Override
    public final boolean add(Object obj) {
        byte b = this.a;
        Serializable serializable = this.f;
        switch (b) {
            case 0:
                g();
                boolean isEmpty = this.c.isEmpty();
                boolean add = this.c.add(obj);
                if (add) {
                    ((a3) serializable).f++;
                    if (isEmpty) {
                        c();
                    }
                }
                return add;
            case 1:
                zzb();
                boolean isEmpty2 = this.c.isEmpty();
                boolean add2 = this.c.add(obj);
                if (add2) {
                    ((blg) serializable).d++;
                    if (isEmpty2) {
                        k();
                        return true;
                    }
                }
                return add2;
            default:
                zzb();
                boolean isEmpty3 = this.c.isEmpty();
                boolean add3 = this.c.add(obj);
                if (add3 && isEmpty3) {
                    k();
                    return true;
                }
                return add3;
        }
    }

    @Override
    public final boolean addAll(int i, Collection collection) {
        byte b = this.a;
        Serializable serializable = this.h;
        boolean z = false;
        switch (b) {
            case 0:
                if (!collection.isEmpty()) {
                    int size = size();
                    z = ((List) this.c).addAll(i, collection);
                    if (z) {
                        ((a3) serializable).f += this.c.size() - size;
                        if (size == 0) {
                            c();
                        }
                    }
                }
                return z;
            case 1:
                if (collection.isEmpty()) {
                    return false;
                }
                int size2 = size();
                boolean addAll = ((List) this.c).addAll(i, collection);
                if (addAll) {
                    ((blg) serializable).d += this.c.size() - size2;
                    if (size2 == 0) {
                        k();
                        return true;
                    }
                }
                return addAll;
            default:
                if (collection.isEmpty()) {
                    return false;
                }
                int size3 = size();
                boolean addAll2 = ((List) this.c).addAll(i, collection);
                if (addAll2) {
                    this.c.size();
                    if (size3 == 0) {
                        k();
                        return true;
                    }
                }
                return addAll2;
        }
    }

    public final void c() {
        n3 n3Var = (n3) this.e;
        if (n3Var != null) {
            n3Var.c();
        } else {
            ((a3) this.f).e.put(this.b, this.c);
        }
    }

    @Override
    public final void clear() {
        byte b = this.a;
        Serializable serializable = this.f;
        switch (b) {
            case 0:
                int size = size();
                if (size != 0) {
                    this.c.clear();
                    ((a3) serializable).f -= size;
                    h();
                    return;
                }
                return;
            case 1:
                int size2 = size();
                if (size2 != 0) {
                    this.c.clear();
                    ((blg) serializable).d -= size2;
                    l();
                    return;
                }
                return;
            default:
                if (size() != 0) {
                    this.c.clear();
                    l();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        switch (this.a) {
            case 0:
                g();
                return this.c.contains(obj);
            case 1:
                zzb();
                return this.c.contains(obj);
            default:
                zzb();
                return this.c.contains(obj);
        }
    }

    @Override
    public final boolean containsAll(Collection collection) {
        switch (this.a) {
            case 0:
                g();
                return this.c.containsAll(collection);
            case 1:
                zzb();
                return this.c.containsAll(collection);
            default:
                zzb();
                return this.c.containsAll(collection);
        }
    }

    @Override
    public final boolean equals(Object obj) {
        switch (this.a) {
            case 0:
                if (obj == this) {
                    return true;
                }
                g();
                return this.c.equals(obj);
            case 1:
                if (obj == this) {
                    return true;
                }
                zzb();
                return this.c.equals(obj);
            default:
                if (obj == this) {
                    return true;
                }
                zzb();
                return this.c.equals(obj);
        }
    }

    public final void g() {
        Collection collection;
        n3 n3Var = (n3) this.e;
        if (n3Var != null) {
            n3Var.g();
            if (n3Var.c != this.d) {
                uh.c();
            }
        } else if (this.c.isEmpty() && (collection = (Collection) ((a3) this.f).e.get(this.b)) != null) {
            this.c = collection;
        }
    }

    @Override
    public final Object get(int i) {
        switch (this.a) {
            case 0:
                g();
                return ((List) this.c).get(i);
            case 1:
                zzb();
                return ((List) this.c).get(i);
            default:
                zzb();
                return ((List) this.c).get(i);
        }
    }

    public final void h() {
        n3 n3Var = (n3) this.e;
        if (n3Var != null) {
            n3Var.h();
        } else if (this.c.isEmpty()) {
            ((a3) this.f).e.remove(this.b);
        }
    }

    @Override
    public final int hashCode() {
        switch (this.a) {
            case 0:
                g();
                return this.c.hashCode();
            case 1:
                zzb();
                return this.c.hashCode();
            default:
                zzb();
                return this.c.hashCode();
        }
    }

    @Override
    public final int indexOf(Object obj) {
        switch (this.a) {
            case 0:
                g();
                return ((List) this.c).indexOf(obj);
            case 1:
                zzb();
                return ((List) this.c).indexOf(obj);
            default:
                zzb();
                return ((List) this.c).indexOf(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                g();
                return new e3(this);
            case 1:
                zzb();
                return new e3(this, (byte) 0);
            default:
                zzb();
                return new e3(this, (char) 0);
        }
    }

    public final void k() {
        byte b = this.a;
        Object obj = this.b;
        Serializable serializable = this.f;
        AbstractCollection abstractCollection = this.e;
        switch (b) {
            case 1:
                n3 n3Var = (n3) abstractCollection;
                if (n3Var != null) {
                    n3Var.k();
                    return;
                } else {
                    ((blg) serializable).c.put(obj, this.c);
                    return;
                }
            default:
                n3 n3Var2 = (n3) abstractCollection;
                if (n3Var2 != null) {
                    n3Var2.k();
                    return;
                } else {
                    ((avi) serializable).c.put(obj, this.c);
                    return;
                }
        }
    }

    public final void l() {
        byte b = this.a;
        Object obj = this.b;
        Serializable serializable = this.f;
        AbstractCollection abstractCollection = this.e;
        switch (b) {
            case 1:
                n3 n3Var = (n3) abstractCollection;
                if (n3Var != null) {
                    n3Var.l();
                    return;
                } else if (this.c.isEmpty()) {
                    ((blg) serializable).c.remove(obj);
                    return;
                } else {
                    return;
                }
            default:
                n3 n3Var2 = (n3) abstractCollection;
                if (n3Var2 != null) {
                    n3Var2.l();
                    return;
                } else if (this.c.isEmpty()) {
                    ((avi) serializable).c.remove(obj);
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final int lastIndexOf(Object obj) {
        switch (this.a) {
            case 0:
                g();
                return ((List) this.c).lastIndexOf(obj);
            case 1:
                zzb();
                return ((List) this.c).lastIndexOf(obj);
            default:
                zzb();
                return ((List) this.c).lastIndexOf(obj);
        }
    }

    @Override
    public final ListIterator listIterator() {
        switch (this.a) {
            case 0:
                g();
                return new m3(this);
            case 1:
                zzb();
                return new ckg(this);
            default:
                zzb();
                return new lsi(this);
        }
    }

    @Override
    public final Object remove(int i) {
        byte b = this.a;
        Serializable serializable = this.h;
        switch (b) {
            case 0:
                g();
                Object remove = ((List) this.c).remove(i);
                a3 a3Var = (a3) serializable;
                a3Var.f--;
                h();
                return remove;
            case 1:
                zzb();
                Object remove2 = ((List) this.c).remove(i);
                blg blgVar = (blg) serializable;
                blgVar.d--;
                l();
                return remove2;
            default:
                zzb();
                Object remove3 = ((List) this.c).remove(i);
                l();
                return remove3;
        }
    }

    @Override
    public final boolean removeAll(Collection collection) {
        byte b = this.a;
        Serializable serializable = this.f;
        boolean z = false;
        switch (b) {
            case 0:
                if (!collection.isEmpty()) {
                    int size = size();
                    z = this.c.removeAll(collection);
                    if (z) {
                        ((a3) serializable).f += this.c.size() - size;
                        h();
                    }
                }
                return z;
            case 1:
                if (!collection.isEmpty()) {
                    int size2 = size();
                    z = this.c.removeAll(collection);
                    if (z) {
                        ((blg) serializable).d += this.c.size() - size2;
                        l();
                    }
                }
                return z;
            default:
                if (!collection.isEmpty()) {
                    size();
                    z = this.c.removeAll(collection);
                    if (z) {
                        this.c.size();
                        l();
                    }
                }
                return z;
        }
    }

    @Override
    public final boolean retainAll(Collection collection) {
        byte b = this.a;
        Serializable serializable = this.f;
        switch (b) {
            case 0:
                collection.getClass();
                int size = size();
                boolean retainAll = this.c.retainAll(collection);
                if (retainAll) {
                    ((a3) serializable).f += this.c.size() - size;
                    h();
                }
                return retainAll;
            case 1:
                collection.getClass();
                int size2 = size();
                boolean retainAll2 = this.c.retainAll(collection);
                if (retainAll2) {
                    ((blg) serializable).d += this.c.size() - size2;
                    l();
                }
                return retainAll2;
            default:
                collection.getClass();
                size();
                boolean retainAll3 = this.c.retainAll(collection);
                if (retainAll3) {
                    this.c.size();
                    l();
                }
                return retainAll3;
        }
    }

    @Override
    public final Object set(int i, Object obj) {
        switch (this.a) {
            case 0:
                g();
                return ((List) this.c).set(i, obj);
            case 1:
                zzb();
                return ((List) this.c).set(i, obj);
            default:
                zzb();
                return ((List) this.c).set(i, obj);
        }
    }

    @Override
    public final int size() {
        switch (this.a) {
            case 0:
                g();
                return this.c.size();
            case 1:
                zzb();
                return this.c.size();
            default:
                zzb();
                return this.c.size();
        }
    }

    @Override
    public final List subList(int i, int i2) {
        byte b = this.a;
        Serializable serializable = this.h;
        Object obj = this.b;
        AbstractCollection abstractCollection = this.e;
        switch (b) {
            case 0:
                g();
                a3 a3Var = (a3) serializable;
                List subList = ((List) this.c).subList(i, i2);
                n3 n3Var = (n3) abstractCollection;
                if (n3Var != null) {
                    this = n3Var;
                }
                if (subList instanceof RandomAccess) {
                    return new n3(a3Var, obj, subList, this);
                }
                return new n3(a3Var, obj, subList, this);
            case 1:
                zzb();
                blg blgVar = (blg) serializable;
                List subList2 = ((List) this.c).subList(i, i2);
                n3 n3Var2 = (n3) abstractCollection;
                if (n3Var2 != null) {
                    this = n3Var2;
                }
                if (subList2 instanceof RandomAccess) {
                    return new n3(blgVar, obj, subList2, this);
                }
                return new n3(blgVar, obj, subList2, this);
            default:
                zzb();
                List subList3 = ((List) this.c).subList(i, i2);
                n3 n3Var3 = (n3) abstractCollection;
                if (n3Var3 != null) {
                    this = n3Var3;
                }
                avi aviVar = (avi) serializable;
                if (subList3 instanceof RandomAccess) {
                    return new n3(aviVar, obj, subList3, this);
                }
                return new n3(aviVar, obj, subList3, this);
        }
    }

    @Override
    public final String toString() {
        switch (this.a) {
            case 0:
                g();
                return this.c.toString();
            case 1:
                zzb();
                return this.c.toString();
            default:
                zzb();
                return this.c.toString();
        }
    }

    public final void zzb() {
        Collection collection;
        Collection collection2;
        byte b = this.a;
        Object obj = this.b;
        Serializable serializable = this.f;
        Collection collection3 = this.d;
        AbstractCollection abstractCollection = this.e;
        switch (b) {
            case 1:
                n3 n3Var = (n3) abstractCollection;
                if (n3Var != null) {
                    n3Var.zzb();
                    if (n3Var.c != collection3) {
                        uh.c();
                        return;
                    }
                    return;
                } else if (this.c.isEmpty() && (collection = (Collection) ((blg) serializable).c.get(obj)) != null) {
                    this.c = collection;
                    return;
                } else {
                    return;
                }
            default:
                n3 n3Var2 = (n3) abstractCollection;
                if (n3Var2 != null) {
                    n3Var2.zzb();
                    if (n3Var2.c != collection3) {
                        uh.c();
                        return;
                    }
                    return;
                } else if (this.c.isEmpty() && (collection2 = (Collection) ((avi) serializable).c.get(obj)) != null) {
                    this.c = collection2;
                    return;
                } else {
                    return;
                }
        }
    }

    public n3(avi aviVar, Object obj, List list, n3 n3Var) {
        this.h = aviVar;
        this.f = aviVar;
        this.b = obj;
        this.c = list;
        this.e = n3Var;
        this.d = n3Var == null ? null : n3Var.c;
    }

    public n3(a3 a3Var, Object obj, List list, n3 n3Var) {
        this.h = a3Var;
        this.f = a3Var;
        this.b = obj;
        this.c = list;
        this.e = n3Var;
        this.d = n3Var == null ? null : n3Var.c;
    }

    @Override
    public final ListIterator listIterator(int i) {
        switch (this.a) {
            case 0:
                g();
                return new m3(this, i);
            case 1:
                zzb();
                return new ckg(this, i);
            default:
                zzb();
                return new lsi(this, i);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        Serializable serializable = this.f;
        switch (b) {
            case 0:
                g();
                boolean remove = this.c.remove(obj);
                if (remove) {
                    a3 a3Var = (a3) serializable;
                    a3Var.f--;
                    h();
                }
                return remove;
            case 1:
                zzb();
                boolean remove2 = this.c.remove(obj);
                if (remove2) {
                    blg blgVar = (blg) serializable;
                    blgVar.d--;
                    l();
                }
                return remove2;
            default:
                zzb();
                boolean remove3 = this.c.remove(obj);
                if (remove3) {
                    l();
                }
                return remove3;
        }
    }

    @Override
    public final void add(int i, Object obj) {
        byte b = this.a;
        Serializable serializable = this.h;
        switch (b) {
            case 0:
                g();
                boolean isEmpty = this.c.isEmpty();
                ((List) this.c).add(i, obj);
                ((a3) serializable).f++;
                if (isEmpty) {
                    c();
                    return;
                }
                return;
            case 1:
                zzb();
                boolean isEmpty2 = this.c.isEmpty();
                ((List) this.c).add(i, obj);
                ((blg) serializable).d++;
                if (isEmpty2) {
                    k();
                    return;
                }
                return;
            default:
                zzb();
                boolean isEmpty3 = this.c.isEmpty();
                ((List) this.c).add(i, obj);
                if (isEmpty3) {
                    k();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean addAll(Collection collection) {
        byte b = this.a;
        Serializable serializable = this.f;
        boolean z = false;
        switch (b) {
            case 0:
                if (!collection.isEmpty()) {
                    int size = size();
                    z = this.c.addAll(collection);
                    if (z) {
                        ((a3) serializable).f += this.c.size() - size;
                        if (size == 0) {
                            c();
                        }
                    }
                }
                return z;
            case 1:
                if (collection.isEmpty()) {
                    return false;
                }
                int size2 = size();
                boolean addAll = this.c.addAll(collection);
                if (addAll) {
                    ((blg) serializable).d += this.c.size() - size2;
                    if (size2 == 0) {
                        k();
                        return true;
                    }
                }
                return addAll;
            default:
                if (collection.isEmpty()) {
                    return false;
                }
                int size3 = size();
                boolean addAll2 = this.c.addAll(collection);
                if (addAll2) {
                    this.c.size();
                    if (size3 == 0) {
                        k();
                        return true;
                    }
                }
                return addAll2;
        }
    }
}

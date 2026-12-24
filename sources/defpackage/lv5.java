package defpackage;

import j$.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.function.UnaryOperator;
public abstract class lv5 extends fv5 implements List, RandomAccess, j$.util.List {
    public static final jv5 b = new jv5(gk9.e, 0);

    public static gk9 o(int i, Object[] objArr) {
        if (i == 0) {
            return gk9.e;
        }
        return new gk9(i, objArr);
    }

    public static iv5 p() {
        return new dv5(4);
    }

    public static lv5 q(Collection collection) {
        if (collection instanceof fv5) {
            lv5 c = ((fv5) collection).c();
            if (c.m()) {
                Object[] array = c.toArray(fv5.a);
                return o(array.length, array);
            }
            return c;
        }
        Object[] array2 = collection.toArray();
        i9f.a(array2.length, array2);
        return o(array2.length, array2);
    }

    public static gk9 r(Object[] objArr) {
        if (objArr.length == 0) {
            return gk9.e;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        i9f.a(objArr2.length, objArr2);
        return o(objArr2.length, objArr2);
    }

    public static gk9 t(Long l, Long l2, Long l3, Long l4, Long l5) {
        Object[] objArr = {l, l2, l3, l4, l5};
        i9f.a(5, objArr);
        return o(5, objArr);
    }

    public static gk9 u(Object obj) {
        Object[] objArr = {obj};
        i9f.a(1, objArr);
        return o(1, objArr);
    }

    public static gk9 v(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        i9f.a(2, objArr);
        return o(2, objArr);
    }

    public static gk9 w(Comparator comparator, List list) {
        List list2;
        comparator.getClass();
        if (list instanceof Collection) {
            list2 = list;
        } else {
            Iterator it = list.iterator();
            ArrayList arrayList = new ArrayList();
            it.getClass();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            list2 = arrayList;
        }
        Object[] array = list2.toArray();
        i9f.a(array.length, array);
        Arrays.sort(array, comparator);
        return o(array.length, array);
    }

    @Override
    public final void add(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean contains(Object obj) {
        if (indexOf(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof List) {
                List list = (List) obj;
                int size = size();
                if (size == list.size()) {
                    if (list instanceof RandomAccess) {
                        for (int i = 0; i < size; i++) {
                            if (n9f.a(get(i), list.get(i))) {
                            }
                        }
                    } else {
                        Iterator it = list.iterator();
                        for (Object obj2 : this) {
                            if (it.hasNext()) {
                                if (!n9f.a(obj2, it.next())) {
                                }
                            }
                        }
                        return !it.hasNext();
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override
    public final int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = ~(~(get(i2).hashCode() + (i * 31)));
        }
        return i;
    }

    @Override
    public int i(int i, Object[] objArr) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override
    public final int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (obj.equals(get(i))) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override
    public final int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override
    public final xmc n() {
        return listIterator(0);
    }

    @Override
    public final Object remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void replaceAll(UnaryOperator unaryOperator) {
        List.CC.$default$replaceAll(this, unaryOperator);
    }

    @Override
    public final jv5 listIterator(int i) {
        uaf.m(i, size());
        if (isEmpty()) {
            return b;
        }
        return new jv5(this, i);
    }

    @Override
    public final Object set(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void sort(Comparator comparator) {
        List.CC.$default$sort(this, comparator);
    }

    @Override
    public lv5 subList(int i, int i2) {
        uaf.n(i, i2, size());
        int i3 = i2 - i;
        if (i3 == size()) {
            return this;
        }
        if (i3 == 0) {
            return gk9.e;
        }
        return new kv5(this, i, i3);
    }

    @Override
    public final lv5 c() {
        return this;
    }
}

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
public abstract class sq5 extends mq5 implements List, RandomAccess, j$.util.List {
    public static final qq5 b = new qq5(yc9.e, 0);

    public static yc9 o(int i, Object[] objArr) {
        if (i == 0) {
            return yc9.e;
        }
        return new yc9(i, objArr);
    }

    public static pq5 p() {
        return new kq5(4);
    }

    public static sq5 q(Collection collection) {
        if (collection instanceof mq5) {
            sq5 h = ((mq5) collection).h();
            if (h.m()) {
                Object[] array = h.toArray(mq5.a);
                return o(array.length, array);
            }
            return h;
        }
        Object[] array2 = collection.toArray();
        jze.a(array2.length, array2);
        return o(array2.length, array2);
    }

    public static yc9 r(Object[] objArr) {
        if (objArr.length == 0) {
            return yc9.e;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        jze.a(objArr2.length, objArr2);
        return o(objArr2.length, objArr2);
    }

    public static yc9 t(Long l, Long l2, Long l3, Long l4, Long l5) {
        Object[] objArr = {l, l2, l3, l4, l5};
        jze.a(5, objArr);
        return o(5, objArr);
    }

    public static yc9 u(Object obj) {
        Object[] objArr = {obj};
        jze.a(1, objArr);
        return o(1, objArr);
    }

    public static yc9 v(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        jze.a(2, objArr);
        return o(2, objArr);
    }

    public static yc9 w(Comparator comparator, List list) {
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
        jze.a(array.length, array);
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
                            if (mze.a(get(i), list.get(i))) {
                            }
                        }
                    } else {
                        Iterator it = list.iterator();
                        for (Object obj2 : this) {
                            if (it.hasNext()) {
                                if (!mze.a(obj2, it.next())) {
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
    public final tdc n() {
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
    public final qq5 listIterator(int i) {
        u0f.m(i, size());
        if (isEmpty()) {
            return b;
        }
        return new qq5(this, i);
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
    public sq5 subList(int i, int i2) {
        u0f.n(i, i2, size());
        int i3 = i2 - i;
        if (i3 == size()) {
            return this;
        }
        if (i3 == 0) {
            return yc9.e;
        }
        return new rq5(this, i, i3);
    }

    @Override
    public final sq5 h() {
        return this;
    }
}

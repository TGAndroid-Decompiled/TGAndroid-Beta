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
public abstract class uz5 extends pz5 implements List, RandomAccess, j$.util.List {
    public static final xu4 b = new xu4(hp9.e, 0);

    public static hp9 o(int i, Object[] objArr) {
        if (i == 0) {
            return hp9.e;
        }
        return new hp9(i, objArr);
    }

    public static sz5 p() {
        return new nz5(4);
    }

    public static uz5 q(Collection collection) {
        if (collection instanceof pz5) {
            uz5 f = ((pz5) collection).f();
            if (f.m()) {
                Object[] array = f.toArray(pz5.a);
                return o(array.length, array);
            }
            return f;
        }
        Object[] array2 = collection.toArray();
        ygf.a(array2.length, array2);
        return o(array2.length, array2);
    }

    public static hp9 r(Object[] objArr) {
        if (objArr.length == 0) {
            return hp9.e;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        ygf.a(objArr2.length, objArr2);
        return o(objArr2.length, objArr2);
    }

    public static hp9 t(Long l, Long l2, Long l3, Long l4, Long l5) {
        Object[] objArr = {l, l2, l3, l4, l5};
        ygf.a(5, objArr);
        return o(5, objArr);
    }

    public static hp9 u(Object obj) {
        Object[] objArr = {obj};
        ygf.a(1, objArr);
        return o(1, objArr);
    }

    public static hp9 v(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        ygf.a(2, objArr);
        return o(2, objArr);
    }

    public static hp9 w(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object... objArr) {
        boolean z;
        if (objArr.length <= 2147483635) {
            z = true;
        } else {
            z = false;
        }
        nif.e("the total number of elements must fit in an int", z);
        int length = objArr.length + 12;
        Object[] objArr2 = new Object[length];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        objArr2[6] = obj7;
        objArr2[7] = obj8;
        objArr2[8] = obj9;
        objArr2[9] = obj10;
        objArr2[10] = obj11;
        objArr2[11] = obj12;
        System.arraycopy(objArr, 0, objArr2, 12, objArr.length);
        ygf.a(length, objArr2);
        return o(length, objArr2);
    }

    public static hp9 x(Comparator comparator, Iterable iterable) {
        Collection collection;
        comparator.getClass();
        if (iterable instanceof Collection) {
            collection = (Collection) iterable;
        } else {
            Iterator it = iterable.iterator();
            ArrayList arrayList = new ArrayList();
            it.getClass();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            collection = arrayList;
        }
        Object[] array = collection.toArray();
        ygf.a(array.length, array);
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
                            if (chf.a(get(i), list.get(i))) {
                            }
                        }
                    } else {
                        Iterator it = list.iterator();
                        for (Object obj2 : this) {
                            if (it.hasNext()) {
                                if (!chf.a(obj2, it.next())) {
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
    public int g(int i, Object[] objArr) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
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
    public final xsc n() {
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
    public final xu4 listIterator(int i) {
        nif.m(i, size());
        if (isEmpty()) {
            return b;
        }
        return new xu4(this, i);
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
    public uz5 subList(int i, int i2) {
        nif.n(i, i2, size());
        int i3 = i2 - i;
        if (i3 == size()) {
            return this;
        }
        if (i3 == 0) {
            return hp9.e;
        }
        return new tz5(this, i, i3);
    }

    @Override
    public final uz5 f() {
        return this;
    }
}

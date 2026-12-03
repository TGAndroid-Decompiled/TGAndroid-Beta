package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
public final class uw4 extends AbstractList implements List, RandomAccess {
    public final Object[] a;
    public final fw4[] b;
    public final yw4 c;

    public uw4(List list, fw4[] fw4VarArr, yw4 yw4Var) {
        this.a = list.toArray();
        this.b = fw4VarArr;
        this.c = yw4Var;
    }

    @Override
    public final boolean contains(Object obj) {
        if (indexOf(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override
    public final Object get(int i) {
        Object[] objArr = this.a;
        if (i < objArr.length) {
            return objArr[i];
        }
        return this.c.a(this.b[i - objArr.length]);
    }

    @Override
    public final int indexOf(Object obj) {
        int binarySearch;
        int i = 0;
        while (true) {
            Object[] objArr = this.a;
            if (i < objArr.length) {
                if (objArr[i] == obj) {
                    return i;
                }
                i++;
            } else if (obj instanceof ms6) {
                fw4 b = this.c.b((ms6) obj);
                fw4[] fw4VarArr = this.b;
                if (b != null && (binarySearch = Arrays.binarySearch(fw4VarArr, b, fw4.k)) >= 0 && fw4VarArr[binarySearch] == b) {
                    return objArr.length + binarySearch;
                }
                if (b != null) {
                    for (int i2 = 0; i2 < fw4VarArr.length; i2++) {
                        if (fw4VarArr[i2].a == b.a) {
                            return objArr.length + i2;
                        }
                    }
                    return -1;
                }
                return -1;
            } else {
                return -1;
            }
        }
    }

    @Override
    public final int lastIndexOf(Object obj) {
        return indexOf(obj);
    }

    @Override
    public final int size() {
        return this.a.length + this.b.length;
    }

    @Override
    public final String toString() {
        StringBuilder sb = new StringBuilder("GalleryPhotoList[");
        sb.append(this.a.length);
        sb.append(" + ");
        return ep9.k(sb, this.b.length, "]");
    }
}

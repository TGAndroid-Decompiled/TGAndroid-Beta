package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
public final class dv4 extends AbstractList implements List, RandomAccess {
    public final Object[] a;
    public final ou4[] b;
    public final ci4 c;

    public dv4(List list, ou4[] ou4VarArr, ci4 ci4Var) {
        this.a = list.toArray();
        this.b = ou4VarArr;
        this.c = ci4Var;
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
        return this.c.M(this.b[i - objArr.length]);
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
            } else if (obj instanceof lq6) {
                ou4 O = this.c.O((lq6) obj);
                ou4[] ou4VarArr = this.b;
                if (O != null && (binarySearch = Arrays.binarySearch(ou4VarArr, O, ou4.k)) >= 0 && ou4VarArr[binarySearch] == O) {
                    return objArr.length + binarySearch;
                }
                if (O != null) {
                    for (int i2 = 0; i2 < ou4VarArr.length; i2++) {
                        if (ou4VarArr[i2].a == O.a) {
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
        return mk9.l(sb, this.b.length, "]");
    }
}

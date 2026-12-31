package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
public final class ow4 extends AbstractList implements List, RandomAccess {
    public final Object[] a;
    public final zv4[] b;
    public final bn3 c;

    public ow4(List list, zv4[] zv4VarArr, bn3 bn3Var) {
        this.a = list.toArray();
        this.b = zv4VarArr;
        this.c = bn3Var;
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
        return this.c.o(this.b[i - objArr.length]);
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
            } else if (obj instanceof ds6) {
                zv4 p = this.c.p((ds6) obj);
                zv4[] zv4VarArr = this.b;
                if (p != null && (binarySearch = Arrays.binarySearch(zv4VarArr, p, zv4.k)) >= 0 && zv4VarArr[binarySearch] == p) {
                    return objArr.length + binarySearch;
                }
                if (p != null) {
                    for (int i2 = 0; i2 < zv4VarArr.length; i2++) {
                        if (zv4VarArr[i2].a == p.a) {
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
        return loa.l(sb, this.b.length, "]");
    }
}

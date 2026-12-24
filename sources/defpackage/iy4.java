package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
public final class iy4 extends AbstractList implements List, RandomAccess {
    public final Object[] a;
    public final sx4[] b;
    public final en4 c;

    public iy4(List list, sx4[] sx4VarArr, en4 en4Var) {
        this.a = list.toArray();
        this.b = sx4VarArr;
        this.c = en4Var;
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
        return this.c.I(this.b[i - objArr.length]);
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
            } else if (obj instanceof xv6) {
                sx4 L = this.c.L((xv6) obj);
                sx4[] sx4VarArr = this.b;
                if (L != null && (binarySearch = Arrays.binarySearch(sx4VarArr, L, sx4.k)) >= 0 && sx4VarArr[binarySearch] == L) {
                    return objArr.length + binarySearch;
                }
                if (L != null) {
                    for (int i2 = 0; i2 < sx4VarArr.length; i2++) {
                        if (sx4VarArr[i2].a == L.a) {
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
        return nu9.l(sb, this.b.length, "]");
    }
}

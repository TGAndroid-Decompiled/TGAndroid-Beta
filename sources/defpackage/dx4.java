package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
public final class dx4 extends AbstractList implements List, RandomAccess {
    public final Object[] a;
    public final nw4[] b;
    public final ap3 c;

    public dx4(List list, nw4[] nw4VarArr, ap3 ap3Var) {
        this.a = list.toArray();
        this.b = nw4VarArr;
        this.c = ap3Var;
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
        return this.c.C(this.b[i - objArr.length]);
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
            } else if (obj instanceof ws6) {
                nw4 I = this.c.I((ws6) obj);
                nw4[] nw4VarArr = this.b;
                if (I != null && (binarySearch = Arrays.binarySearch(nw4VarArr, I, nw4.k)) >= 0 && nw4VarArr[binarySearch] == I) {
                    return objArr.length + binarySearch;
                }
                if (I != null) {
                    for (int i2 = 0; i2 < nw4VarArr.length; i2++) {
                        if (nw4VarArr[i2].a == I.a) {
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
        return io9.k(sb, this.b.length, "]");
    }
}

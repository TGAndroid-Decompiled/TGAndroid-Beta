package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
public final class nx4 extends AbstractList implements List, RandomAccess {
    public final Object[] a;
    public final xw4[] b;
    public final tm4 c;

    public nx4(List list, xw4[] xw4VarArr, tm4 tm4Var) {
        this.a = list.toArray();
        this.b = xw4VarArr;
        this.c = tm4Var;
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
        return this.c.S(this.b[i - objArr.length]);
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
            } else if (obj instanceof hu6) {
                xw4 W = this.c.W((hu6) obj);
                xw4[] xw4VarArr = this.b;
                if (W != null && (binarySearch = Arrays.binarySearch(xw4VarArr, W, xw4.k)) >= 0 && xw4VarArr[binarySearch] == W) {
                    return objArr.length + binarySearch;
                }
                if (W != null) {
                    for (int i2 = 0; i2 < xw4VarArr.length; i2++) {
                        if (xw4VarArr[i2].a == W.a) {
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
        return op9.l(sb, this.b.length, "]");
    }
}

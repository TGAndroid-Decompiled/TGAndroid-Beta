package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
public final class sw4 extends AbstractList implements List, RandomAccess {
    public final Object[] a;
    public final dw4[] b;
    public final ww4 c;

    public sw4(List list, dw4[] dw4VarArr, ww4 ww4Var) {
        this.a = list.toArray();
        this.b = dw4VarArr;
        this.c = ww4Var;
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
            } else if (obj instanceof ks6) {
                dw4 b = this.c.b((ks6) obj);
                dw4[] dw4VarArr = this.b;
                if (b != null && (binarySearch = Arrays.binarySearch(dw4VarArr, b, dw4.k)) >= 0 && dw4VarArr[binarySearch] == b) {
                    return objArr.length + binarySearch;
                }
                if (b != null) {
                    for (int i2 = 0; i2 < dw4VarArr.length; i2++) {
                        if (dw4VarArr[i2].a == b.a) {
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
        return cn9.l(sb, this.b.length, "]");
    }
}

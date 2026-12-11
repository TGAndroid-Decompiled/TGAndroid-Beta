package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
public final class lx4 extends AbstractList implements List, RandomAccess {
    public final Object[] a;
    public final vw4[] b;
    public final w64 c;

    public lx4(List list, vw4[] vw4VarArr, w64 w64Var) {
        this.a = list.toArray();
        this.b = vw4VarArr;
        this.c = w64Var;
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
            } else if (obj instanceof vt6) {
                vw4 R = this.c.R((vt6) obj);
                vw4[] vw4VarArr = this.b;
                if (R != null && (binarySearch = Arrays.binarySearch(vw4VarArr, R, vw4.k)) >= 0 && vw4VarArr[binarySearch] == R) {
                    return objArr.length + binarySearch;
                }
                if (R != null) {
                    for (int i2 = 0; i2 < vw4VarArr.length; i2++) {
                        if (vw4VarArr[i2].a == R.a) {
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
        return gp9.l(sb, this.b.length, "]");
    }
}

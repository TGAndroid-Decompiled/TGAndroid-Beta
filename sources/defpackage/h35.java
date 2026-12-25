package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
public final class h35 extends AbstractList implements List, RandomAccess {
    public final Object[] a;
    public final s25[] b;
    public final sp4 c;

    public h35(List list, s25[] s25VarArr, sp4 sp4Var) {
        this.a = list.toArray();
        this.b = s25VarArr;
        this.c = sp4Var;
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
        return this.c.B(this.b[i - objArr.length]);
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
            } else if (obj instanceof l17) {
                s25 D = this.c.D((l17) obj);
                s25[] s25VarArr = this.b;
                if (D != null && (binarySearch = Arrays.binarySearch(s25VarArr, D, s25.k)) >= 0 && s25VarArr[binarySearch] == D) {
                    return objArr.length + binarySearch;
                }
                if (D != null) {
                    for (int i2 = 0; i2 < s25VarArr.length; i2++) {
                        if (s25VarArr[i2].a == D.a) {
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
        return bxb.j(sb, this.b.length, "]");
    }
}

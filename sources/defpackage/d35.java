package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
public final class d35 extends AbstractList implements List, RandomAccess {
    public final Object[] a;
    public final o25[] b;
    public final h35 c;

    public d35(List list, o25[] o25VarArr, h35 h35Var) {
        this.a = list.toArray();
        this.b = o25VarArr;
        this.c = h35Var;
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
            } else if (obj instanceof t17) {
                o25 b = this.c.b((t17) obj);
                o25[] o25VarArr = this.b;
                if (b != null && (binarySearch = Arrays.binarySearch(o25VarArr, b, o25.k)) >= 0 && o25VarArr[binarySearch] == b) {
                    return objArr.length + binarySearch;
                }
                if (b != null) {
                    for (int i2 = 0; i2 < o25VarArr.length; i2++) {
                        if (o25VarArr[i2].a == b.a) {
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
        return ayb.j(sb, this.b.length, "]");
    }
}

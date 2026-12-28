package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
public final class dz4 extends AbstractList implements List, RandomAccess {
    public final Object[] a;
    public final oy4[] b;
    public final mk4 c;

    public dz4(List list, oy4[] oy4VarArr, mk4 mk4Var) {
        this.a = list.toArray();
        this.b = oy4VarArr;
        this.c = mk4Var;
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
        return this.c.H1(this.b[i - objArr.length]);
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
            } else if (obj instanceof uu6) {
                oy4 a2 = this.c.a2((uu6) obj);
                oy4[] oy4VarArr = this.b;
                if (a2 != null && (binarySearch = Arrays.binarySearch(oy4VarArr, a2, oy4.k)) >= 0 && oy4VarArr[binarySearch] == a2) {
                    return objArr.length + binarySearch;
                }
                if (a2 != null) {
                    for (int i2 = 0; i2 < oy4VarArr.length; i2++) {
                        if (oy4VarArr[i2].a == a2.a) {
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
        return emb.k(sb, this.b.length, "]");
    }
}

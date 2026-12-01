package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
public final class bw4 extends AbstractList implements RandomAccess {
    public final lv4[] a;
    public final fo3 b;

    public bw4(lv4[] lv4VarArr, fo3 fo3Var) {
        this.a = lv4VarArr;
        this.b = fo3Var;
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
        return this.b.B(this.a[i]);
    }

    @Override
    public final int indexOf(Object obj) {
        lv4 lv4Var;
        if (obj instanceof sr6) {
            lv4Var = this.b.J((sr6) obj);
        } else {
            lv4Var = null;
        }
        if (lv4Var != null) {
            i13 i13Var = lv4.k;
            lv4[] lv4VarArr = this.a;
            int binarySearch = Arrays.binarySearch(lv4VarArr, lv4Var, i13Var);
            if (binarySearch >= 0 && lv4VarArr[binarySearch] == lv4Var) {
                return binarySearch;
            }
            for (int i = 0; i < lv4VarArr.length; i++) {
                if (lv4VarArr[i].a == lv4Var.a) {
                    return i;
                }
            }
            return -1;
        }
        return -1;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        return indexOf(obj);
    }

    @Override
    public final int size() {
        return this.a.length;
    }
}

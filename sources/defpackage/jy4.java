package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
public final class jy4 extends AbstractList implements RandomAccess {
    public final sx4[] a;
    public final en4 b;

    public jy4(sx4[] sx4VarArr, en4 en4Var) {
        this.a = sx4VarArr;
        this.b = en4Var;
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
        return this.b.I(this.a[i]);
    }

    @Override
    public final int indexOf(Object obj) {
        sx4 sx4Var;
        if (obj instanceof xv6) {
            sx4Var = this.b.L((xv6) obj);
        } else {
            sx4Var = null;
        }
        if (sx4Var != null) {
            t23 t23Var = sx4.k;
            sx4[] sx4VarArr = this.a;
            int binarySearch = Arrays.binarySearch(sx4VarArr, sx4Var, t23Var);
            if (binarySearch >= 0 && sx4VarArr[binarySearch] == sx4Var) {
                return binarySearch;
            }
            for (int i = 0; i < sx4VarArr.length; i++) {
                if (sx4VarArr[i].a == sx4Var.a) {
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

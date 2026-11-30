package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
public final class ev4 extends AbstractList implements RandomAccess {
    public final ou4[] a;
    public final zh4 b;

    public ev4(ou4[] ou4VarArr, zh4 zh4Var) {
        this.a = ou4VarArr;
        this.b = zh4Var;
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
        return this.b.M(this.a[i]);
    }

    @Override
    public final int indexOf(Object obj) {
        ou4 ou4Var;
        if (obj instanceof uq6) {
            ou4Var = this.b.O((uq6) obj);
        } else {
            ou4Var = null;
        }
        if (ou4Var != null) {
            p03 p03Var = ou4.k;
            ou4[] ou4VarArr = this.a;
            int binarySearch = Arrays.binarySearch(ou4VarArr, ou4Var, p03Var);
            if (binarySearch >= 0 && ou4VarArr[binarySearch] == ou4Var) {
                return binarySearch;
            }
            for (int i = 0; i < ou4VarArr.length; i++) {
                if (ou4VarArr[i].a == ou4Var.a) {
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

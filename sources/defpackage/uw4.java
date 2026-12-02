package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
public final class uw4 extends AbstractList implements RandomAccess {
    public final ew4[] a;
    public final xw4 b;

    public uw4(ew4[] ew4VarArr, xw4 xw4Var) {
        this.a = ew4VarArr;
        this.b = xw4Var;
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
        return this.b.a(this.a[i]);
    }

    @Override
    public final int indexOf(Object obj) {
        ew4 ew4Var;
        if (obj instanceof ls6) {
            ew4Var = this.b.b((ls6) obj);
        } else {
            ew4Var = null;
        }
        if (ew4Var != null) {
            b23 b23Var = ew4.k;
            ew4[] ew4VarArr = this.a;
            int binarySearch = Arrays.binarySearch(ew4VarArr, ew4Var, b23Var);
            if (binarySearch >= 0 && ew4VarArr[binarySearch] == ew4Var) {
                return binarySearch;
            }
            for (int i = 0; i < ew4VarArr.length; i++) {
                if (ew4VarArr[i].a == ew4Var.a) {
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
